package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class a31 implements Runnable {
    public final byte a;
    public final c31 b;

    public a31(c31 c31Var, byte b) {
        this.a = b;
        this.b = c31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        c31 c31Var = this.b;
        switch (b) {
            case 0:
                c31Var.u = true;
                c31Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = c31Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    c31Var.n = null;
                }
                c31Var.m = -1L;
                c31Var.r.clear();
                MediaCodec mediaCodec = c31Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    c31Var.g.release();
                    c31Var.g = null;
                }
                c31Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = c31Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    c31Var.d.dispose();
                    c31Var.d = null;
                }
                Surface surface = c31Var.e;
                if (surface != null) {
                    surface.release();
                    c31Var.e = null;
                }
                c31Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    c31Var.d = create;
                    if (create != null) {
                        c31Var.e = new Surface(c31Var.d.getSurfaceTexture());
                        c31Var.d.startListening(new b31(c31Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    c31Var.v.b(c31Var.a, th);
                    return;
                }
            default:
                c31Var.t = false;
                if (!c31Var.u && c31Var.e != null) {
                    try {
                        c31Var.a();
                        if (!c31Var.f.isEmpty() && !c31Var.t && !c31Var.u) {
                            c31Var.t = true;
                            c31Var.c.postDelayed(new a31(c31Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        c31Var.v.b(c31Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
