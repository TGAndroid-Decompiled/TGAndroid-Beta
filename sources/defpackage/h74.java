package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
public final class h74 extends i74 {
    public final f17 Z;
    public final LogSessionId a0;
    public boolean b0;

    public h74(f17 f17Var, hh2 hh2Var, ry ryVar, LogSessionId logSessionId) {
        super(1, hh2Var, ryVar);
        this.Z = f17Var;
        this.a0 = logSessionId;
    }

    @Override
    public final boolean L() {
        MediaCodec.BufferInfo bufferInfo;
        ia3 b = this.O.b();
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
                    gb3 gb3Var = this.P;
                    if (gb3Var.g(false)) {
                        bufferInfo = gb3Var.a;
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
    public final void M(qq4 qq4Var) {
        a7i.f(!U(qq4Var));
        LogSessionId logSessionId = this.a0;
        f17 f17Var = this.Z;
        gb3 a = ((wk0) f17Var.b).a(re.d(qq4Var), qq4Var, null, false, logSessionId);
        f17Var.c = a.c();
        this.P = a;
    }

    @Override
    public final boolean U(qq4 qq4Var) {
        if (Objects.equals(qq4Var.t, "audio/raw") && pjf.P(qq4Var.Q)) {
            return true;
        }
        return false;
    }

    @Override
    public final String i() {
        return "ExoAssetLoaderAudioRenderer";
    }
}
