package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class htb implements gu6 {
    public final MediaCodec a;
    public final qp6 b;

    public htb(MediaCodec mediaCodec, qp6 qp6Var) {
        this.a = mediaCodec;
        this.b = qp6Var;
        if (Build.VERSION.SDK_INT >= 35 && qp6Var != null) {
            qp6Var.a(mediaCodec);
        }
    }

    @Override
    public final void e(int i, w63 w63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, w63Var.i, j, i2);
    }

    @Override
    public final void f(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void flush() {
        this.a.flush();
    }

    @Override
    public final void g(int i) {
        this.a.releaseOutputBuffer(i, false);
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
    public final void h() {
        this.a.detachOutputSurface();
    }

    @Override
    public final boolean i(zd3 zd3Var) {
        return false;
    }

    @Override
    public final void j(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final int k() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override
    public final int l(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override
    public final void m(e4c e4cVar) {
        e4cVar.run();
    }

    @Override
    public final void n(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final void o(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override
    public final void p(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override
    public final void q(wu6 wu6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, wu6Var, (byte) 1), handler);
    }

    @Override
    public final void r(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override
    public final void release() {
        qp6 qp6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && qp6Var != null) {
                qp6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && qp6Var != null) {
                qp6Var.c(mediaCodec);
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
