package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class t11 implements Runnable {
    public final byte a;
    public final v11 b;

    public t11(v11 v11Var, byte b) {
        this.a = b;
        this.b = v11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        v11 v11Var = this.b;
        switch (b) {
            case 0:
                v11Var.u = true;
                v11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = v11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    v11Var.n = null;
                }
                v11Var.m = -1L;
                v11Var.r.clear();
                MediaCodec mediaCodec = v11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    v11Var.g.release();
                    v11Var.g = null;
                }
                v11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = v11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    v11Var.d.dispose();
                    v11Var.d = null;
                }
                Surface surface = v11Var.e;
                if (surface != null) {
                    surface.release();
                    v11Var.e = null;
                }
                v11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    v11Var.d = create;
                    if (create != null) {
                        v11Var.e = new Surface(v11Var.d.getSurfaceTexture());
                        v11Var.d.startListening(new u11(v11Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    v11Var.v.b(v11Var.a, th);
                    return;
                }
            default:
                v11Var.t = false;
                if (!v11Var.u && v11Var.e != null) {
                    try {
                        v11Var.a();
                        if (!v11Var.f.isEmpty() && !v11Var.t && !v11Var.u) {
                            v11Var.t = true;
                            v11Var.c.postDelayed(new t11(v11Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        v11Var.v.b(v11Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
