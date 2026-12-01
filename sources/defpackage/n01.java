package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class n01 implements Runnable {
    public final byte a;
    public final p01 b;

    public n01(p01 p01Var, byte b) {
        this.a = b;
        this.b = p01Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        p01 p01Var = this.b;
        switch (b) {
            case 0:
                p01Var.u = true;
                p01Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = p01Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    p01Var.n = null;
                }
                p01Var.m = -1L;
                p01Var.r.clear();
                MediaCodec mediaCodec = p01Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    p01Var.g.release();
                    p01Var.g = null;
                }
                p01Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = p01Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    p01Var.d.dispose();
                    p01Var.d = null;
                }
                Surface surface = p01Var.e;
                if (surface != null) {
                    surface.release();
                    p01Var.e = null;
                }
                p01Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    p01Var.d = create;
                    if (create != null) {
                        p01Var.e = new Surface(p01Var.d.getSurfaceTexture());
                        p01Var.d.startListening(new o01(p01Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    p01Var.v.b(p01Var.a, th);
                    return;
                }
            default:
                p01Var.t = false;
                if (!p01Var.u && p01Var.e != null) {
                    try {
                        p01Var.a();
                        if (!p01Var.f.isEmpty() && !p01Var.t && !p01Var.u) {
                            p01Var.t = true;
                            p01Var.c.postDelayed(new n01(p01Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        p01Var.v.b(p01Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
