package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class s11 implements Runnable {
    public final byte a;
    public final u11 b;

    public s11(u11 u11Var, byte b) {
        this.a = b;
        this.b = u11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        u11 u11Var = this.b;
        switch (b) {
            case 0:
                u11Var.u = true;
                u11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = u11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    u11Var.n = null;
                }
                u11Var.m = -1L;
                u11Var.r.clear();
                MediaCodec mediaCodec = u11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    u11Var.g.release();
                    u11Var.g = null;
                }
                u11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = u11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    u11Var.d.dispose();
                    u11Var.d = null;
                }
                Surface surface = u11Var.e;
                if (surface != null) {
                    surface.release();
                    u11Var.e = null;
                }
                u11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    u11Var.d = create;
                    if (create != null) {
                        u11Var.e = new Surface(u11Var.d.getSurfaceTexture());
                        u11Var.d.startListening(new t11(u11Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    u11Var.v.b(u11Var.a, th);
                    return;
                }
            default:
                u11Var.t = false;
                if (!u11Var.u && u11Var.e != null) {
                    try {
                        u11Var.a();
                        if (!u11Var.f.isEmpty() && !u11Var.t && !u11Var.u) {
                            u11Var.t = true;
                            u11Var.c.postDelayed(new s11(u11Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        u11Var.v.b(u11Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
