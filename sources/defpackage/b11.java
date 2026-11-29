package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.view.Surface;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.SurfaceTextureHelper;
public final class b11 implements Runnable {
    public final byte a;
    public final d11 b;

    public b11(d11 d11Var, byte b) {
        this.a = b;
        this.b = d11Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EglBase.Context context = null;
        d11 d11Var = this.b;
        switch (b) {
            case 0:
                d11Var.u = true;
                d11Var.c.removeCallbacksAndMessages(null);
                MediaExtractor mediaExtractor = d11Var.n;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                    d11Var.n = null;
                }
                d11Var.m = -1L;
                d11Var.r.clear();
                MediaCodec mediaCodec = d11Var.g;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused) {
                    }
                    d11Var.g.release();
                    d11Var.g = null;
                }
                d11Var.h = null;
                SurfaceTextureHelper surfaceTextureHelper = d11Var.d;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.stopListening();
                    d11Var.d.dispose();
                    d11Var.d = null;
                }
                Surface surface = d11Var.e;
                if (surface != null) {
                    surface.release();
                    d11Var.e = null;
                }
                d11Var.b.quitSafely();
                return;
            case 1:
                try {
                    EglBase eglBase = VideoCapturerDevice.getEglBase();
                    if (eglBase != null) {
                        context = eglBase.getEglBaseContext();
                    }
                    SurfaceTextureHelper create = SurfaceTextureHelper.create("BroadcastTileTexture", context);
                    d11Var.d = create;
                    if (create != null) {
                        d11Var.e = new Surface(d11Var.d.getSurfaceTexture());
                        d11Var.d.startListening(new c11(d11Var, (byte) 0));
                        return;
                    }
                    throw new IllegalStateException("no SurfaceTextureHelper");
                } catch (Throwable th) {
                    d11Var.v.b(d11Var.a, th);
                    return;
                }
            default:
                d11Var.t = false;
                if (!d11Var.u && d11Var.e != null) {
                    try {
                        d11Var.a();
                        if (!d11Var.f.isEmpty() && !d11Var.t && !d11Var.u) {
                            d11Var.t = true;
                            d11Var.c.postDelayed(new b11(d11Var, (byte) 2), 16L);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        d11Var.v.b(d11Var.a, th2);
                        return;
                    }
                }
                return;
        }
    }
}
