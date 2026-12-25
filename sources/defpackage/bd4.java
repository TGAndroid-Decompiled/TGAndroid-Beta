package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class bd4 extends cd4 {
    public final ma7 Z;
    public final LogSessionId a0;
    public boolean b0;

    public bd4(ma7 ma7Var, nl2 nl2Var, mz mzVar, LogSessionId logSessionId) {
        super(1, nl2Var, mzVar);
        this.Z = ma7Var;
        this.a0 = logSessionId;
    }

    @Override
    public final boolean L() {
        MediaCodec.BufferInfo bufferInfo;
        ze3 b = this.O.b();
        if (b != null) {
            if (!this.b0) {
                if (this.P.e()) {
                    ByteBuffer byteBuffer = b.c;
                    byteBuffer.getClass();
                    byteBuffer.limit(0);
                    b.addFlag(4);
                    this.Q = this.O.g();
                    return false;
                }
                ByteBuffer d = this.P.d();
                if (d != null) {
                    b.b(d.limit());
                    b.c.put(d).flip();
                    xf3 xf3Var = this.P;
                    if (xf3Var.g(false)) {
                        bufferInfo = xf3Var.a;
                    } else {
                        bufferInfo = null;
                    }
                    bufferInfo.getClass();
                    b.e = bufferInfo.presentationTimeUs;
                    b.setFlags(bufferInfo.flags);
                    this.P.j();
                    this.b0 = true;
                }
            }
            if (this.O.g()) {
                this.b0 = false;
                return true;
            }
        }
        return false;
    }

    @Override
    public final void M(gx4 gx4Var) {
        tjf.f(!U(gx4Var));
        LogSessionId logSessionId = this.a0;
        ma7 ma7Var = this.Z;
        xf3 b = ((h73) ma7Var.b).b(ue.d(gx4Var), gx4Var, null, false, logSessionId);
        ma7Var.c = b.c();
        this.P = b;
    }

    @Override
    public final boolean U(gx4 gx4Var) {
        if (Objects.equals(gx4Var.t, "audio/raw") && swc.P(gx4Var.Q)) {
            return true;
        }
        return false;
    }

    @Override
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
