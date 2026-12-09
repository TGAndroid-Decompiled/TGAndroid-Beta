package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class k11 implements Runnable {
    public final byte a;
    public final m11 b;

    public k11(m11 m11Var, byte b) {
        this.a = b;
        this.b = m11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        m11 m11Var = this.b;
        switch (b) {
            case 0:
                m11Var.u = true;
                m11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = m11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    m11Var.n = null;
                }
                m11Var.m = -1L;
                m11Var.r.clear();
                MediaCodec mediaCodec = m11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    m11Var.g.release();
                    m11Var.g = null;
                }
                m11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = m11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    m11Var.d.dispose();
                    m11Var.d = null;
                }
                Surface surface = m11Var.e;
                if (surface != null) {
                    surface.release();
                    m11Var.e = null;
                }
                m11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    m11Var.d = create;
                    if (create != null) {
                        m11Var.e = new Surface(m11Var.d.getSurfaceTexture());
                        m11Var.d.startListening(new l11(m11Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    m11Var.v.b(m11Var.a, th);
                    return;
                }
            default:
                m11Var.t = false;
                if (!m11Var.u && m11Var.e != null) {
                    try {
                        m11Var.a();
                        if (!m11Var.f.isEmpty() && !m11Var.t && !m11Var.u) {
                            m11Var.t = true;
                            m11Var.c.postDelayed(new k11(m11Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        m11Var.v.b(m11Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
