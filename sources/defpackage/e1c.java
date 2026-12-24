package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class e1c implements k07 {
    public final MediaCodec a;
    public final sv6 b;

    public e1c(MediaCodec mediaCodec, sv6 sv6Var) {
        this.a = mediaCodec;
        this.b = sv6Var;
        if (Build.VERSION.SDK_INT >= 35 && sv6Var != null) {
            sv6Var.a(mediaCodec);
        }
    }

    @Override
    public final void c(int i, i93 i93Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, i93Var.i, j, i2);
    }

    @Override
    public final void e(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void f(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override
    public final void flush() {
        this.a.flush();
    }

    @Override
    public final void g() {
        this.a.detachOutputSurface();
    }

    @Override
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override
    public final boolean h(oo4 oo4Var) {
        return false;
    }

    @Override
    public final void i(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final int j() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override
    public final int k(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override
    public final void l(bcc bccVar) {
        bccVar.run();
    }

    @Override
    public final void m(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final void n(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override
    public final void o(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override
    public final void p(b17 b17Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new rz(this, b17Var, (byte) 1), handler);
    }

    @Override
    public final void q(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override
    public final void release() {
        sv6 sv6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && sv6Var != null) {
                sv6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && sv6Var != null) {
                sv6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}
