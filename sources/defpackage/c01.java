package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class c01 implements Runnable {
    public final byte a;
    public final e01 b;

    public c01(e01 e01Var, byte b) {
        this.a = b;
        this.b = e01Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        e01 e01Var = this.b;
        switch (b) {
            case 0:
                e01Var.u = true;
                e01Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = e01Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    e01Var.n = null;
                }
                e01Var.m = -1L;
                e01Var.r.clear();
                MediaCodec mediaCodec = e01Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    e01Var.g.release();
                    e01Var.g = null;
                }
                e01Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = e01Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    e01Var.d.dispose();
                    e01Var.d = null;
                }
                Surface surface = e01Var.e;
                if (surface != null) {
                    surface.release();
                    e01Var.e = null;
                }
                e01Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    e01Var.d = create;
                    if (create != null) {
                        e01Var.e = new Surface(e01Var.d.getSurfaceTexture());
                        e01Var.d.startListening(new d01(e01Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    e01Var.v.b(e01Var.a, th);
                    return;
                }
            default:
                e01Var.t = false;
                if (!e01Var.u && e01Var.e != null) {
                    try {
                        e01Var.a();
                        if (!e01Var.f.isEmpty() && !e01Var.t && !e01Var.u) {
                            e01Var.t = true;
                            e01Var.c.postDelayed(new c01(e01Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        e01Var.v.b(e01Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
