package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class brb implements et6 {
    public final MediaCodec a;
    public final cp6 b;

    public brb(MediaCodec mediaCodec, cp6 cp6Var) {
        this.a = mediaCodec;
        this.b = cp6Var;
        if (Build.VERSION.SDK_INT >= 35 && cp6Var != null) {
            cp6Var.a(mediaCodec);
        }
    }

    @Override
    public final void e(int i, b73 b73Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, b73Var.i, j, i2);
    }

    @Override
    public final void flush() {
        this.a.flush();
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
    public final void j(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override
    public final void k(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override
    public final void l() {
        this.a.detachOutputSurface();
    }

    @Override
    public final void m(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override
    public final int n() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override
    public final int o(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override
    public final boolean p(w64 w64Var) {
        return false;
    }

    @Override
    public final void q(u1c u1cVar) {
        u1cVar.run();
    }

    @Override
    public final void r(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override
    public final void release() {
        cp6 cp6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && cp6Var != null) {
                cp6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && cp6Var != null) {
                cp6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override
    public final void s(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override
    public final void t(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override
    public final void u(vt6 vt6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, vt6Var, (byte) 1), handler);
    }

    @Override
    public final void v(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}
