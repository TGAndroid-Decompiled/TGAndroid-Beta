package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class f11 implements Runnable {
    public final byte a;
    public final h11 b;

    public f11(h11 h11Var, byte b) {
        this.a = b;
        this.b = h11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        h11 h11Var = this.b;
        switch (b) {
            case 0:
                h11Var.u = true;
                h11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = h11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    h11Var.n = null;
                }
                h11Var.m = -1L;
                h11Var.r.clear();
                MediaCodec mediaCodec = h11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    h11Var.g.release();
                    h11Var.g = null;
                }
                h11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = h11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    h11Var.d.dispose();
                    h11Var.d = null;
                }
                Surface surface = h11Var.e;
                if (surface != null) {
                    surface.release();
                    h11Var.e = null;
                }
                h11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    h11Var.d = create;
                    if (create != null) {
                        h11Var.e = new Surface(h11Var.d.getSurfaceTexture());
                        h11Var.d.startListening(new g11(h11Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    h11Var.v.b(h11Var.a, th);
                    return;
                }
            default:
                h11Var.t = false;
                if (!h11Var.u && h11Var.e != null) {
                    try {
                        h11Var.a();
                        if (!h11Var.f.isEmpty() && !h11Var.t && !h11Var.u) {
                            h11Var.t = true;
                            h11Var.c.postDelayed(new f11(h11Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        h11Var.v.b(h11Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
