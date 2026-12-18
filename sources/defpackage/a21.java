package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class a21 implements Runnable {
    public final byte a;
    public final c21 b;

    public a21(c21 c21Var, byte b) {
        this.a = b;
        this.b = c21Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        c21 c21Var = this.b;
        switch (b) {
            case 0:
                c21Var.u = true;
                c21Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = c21Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    c21Var.n = null;
                }
                c21Var.m = -1L;
                c21Var.r.clear();
                MediaCodec mediaCodec = c21Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    c21Var.g.release();
                    c21Var.g = null;
                }
                c21Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = c21Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    c21Var.d.dispose();
                    c21Var.d = null;
                }
                Surface surface = c21Var.e;
                if (surface != null) {
                    surface.release();
                    c21Var.e = null;
                }
                c21Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    c21Var.d = create;
                    if (create != null) {
                        c21Var.e = new Surface(c21Var.d.getSurfaceTexture());
                        c21Var.d.startListening(new b21(c21Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    c21Var.v.b(c21Var.a, th);
                    return;
                }
            default:
                c21Var.t = false;
                if (!c21Var.u && c21Var.e != null) {
                    try {
                        c21Var.a();
                        if (!c21Var.f.isEmpty() && !c21Var.t && !c21Var.u) {
                            c21Var.t = true;
                            c21Var.c.postDelayed(new a21(c21Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        c21Var.v.b(c21Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
