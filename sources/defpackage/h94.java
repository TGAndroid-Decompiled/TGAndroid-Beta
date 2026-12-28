package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class h94 extends i94 {
    public final w37 Z;
    public final LogSessionId a0;
    public boolean b0;

    public h94(w37 w37Var, ti2 ti2Var, vy vyVar, LogSessionId logSessionId) {
        super(1, ti2Var, vyVar);
        this.Z = w37Var;
        this.a0 = logSessionId;
    }

    @Override
    public final boolean L() {
        MediaCodec.BufferInfo bufferInfo;
        wb3 b = this.O.b();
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
                    uc3 uc3Var = this.P;
                    if (uc3Var.g(false)) {
                        bufferInfo = uc3Var.a;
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
    public final void M(dt4 dt4Var) {
        evh.f(!U(dt4Var));
        LogSessionId logSessionId = this.a0;
        w37 w37Var = this.Z;
        uc3 a = ((d43) w37Var.b).a(pe.d(dt4Var), dt4Var, null, false, logSessionId);
        w37Var.c = a.c();
        this.P = a;
    }

    @Override
    public final boolean U(dt4 dt4Var) {
        if (Objects.equals(dt4Var.t, "audio/raw") && t7f.P(dt4Var.Q)) {
            return true;
        }
        return false;
    }

    @Override
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
