package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class h11 implements Runnable {
    public final byte a;
    public final j11 b;

    public h11(j11 j11Var, byte b) {
        this.a = b;
        this.b = j11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        j11 j11Var = this.b;
        switch (b) {
            case 0:
                j11Var.u = true;
                j11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = j11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    j11Var.n = null;
                }
                j11Var.m = -1L;
                j11Var.r.clear();
                MediaCodec mediaCodec = j11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    j11Var.g.release();
                    j11Var.g = null;
                }
                j11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = j11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    j11Var.d.dispose();
                    j11Var.d = null;
                }
                Surface surface = j11Var.e;
                if (surface != null) {
                    surface.release();
                    j11Var.e = null;
                }
                j11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    j11Var.d = create;
                    if (create != null) {
                        j11Var.e = new Surface(j11Var.d.getSurfaceTexture());
                        j11Var.d.startListening(new i11(j11Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    j11Var.v.b(j11Var.a, th);
                    return;
                }
            default:
                j11Var.t = false;
                if (!j11Var.u && j11Var.e != null) {
                    try {
                        j11Var.a();
                        if (!j11Var.f.isEmpty() && !j11Var.t && !j11Var.u) {
                            j11Var.t = true;
                            j11Var.c.postDelayed(new h11(j11Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        j11Var.v.b(j11Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
