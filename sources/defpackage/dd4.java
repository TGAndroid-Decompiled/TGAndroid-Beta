package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class dd4 extends ed4 {
    public final bb7 Z;
    public final LogSessionId a0;
    public boolean b0;

    public dd4(bb7 bb7Var, pl2 pl2Var, mz mzVar, LogSessionId logSessionId) {
        super(1, pl2Var, mzVar);
        this.Z = bb7Var;
        this.a0 = logSessionId;
    }

    @Override
    public final boolean L() {
        MediaCodec.BufferInfo bufferInfo;
        bf3 b = this.O.b();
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
                    zf3 zf3Var = this.P;
                    if (zf3Var.g(false)) {
                        bufferInfo = zf3Var.a;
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
    public final void M(ix4 ix4Var) {
        alf.f(!U(ix4Var));
        LogSessionId logSessionId = this.a0;
        bb7 bb7Var = this.Z;
        zf3 b = ((j73) bb7Var.b).b(ue.d(ix4Var), ix4Var, null, false, logSessionId);
        bb7Var.c = b.c();
        this.P = b;
    }

    @Override
    public final boolean U(ix4 ix4Var) {
        if (Objects.equals(ix4Var.t, "audio/raw") && ayc.P(ix4Var.Q)) {
            return true;
        }
        return false;
    }

    @Override
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
