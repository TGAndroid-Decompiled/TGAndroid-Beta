package defpackage;

import java.nio.ByteBuffer;
public final class kf3 extends yqa implements mjb {
    public final String r;
    public final vjb s;

    public kf3(String str, vjb vjbVar) {
        super(new rjb[2], new sjb[2]);
        this.r = str;
        q(1024);
        this.s = vjbVar;
    }

    @Override
    public final ya3 f() {
        return new rjb();
    }

    @Override
    public final ab3 g() {
        return new dra(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final wa3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final wa3 i(ya3 ya3Var, ab3 ab3Var, boolean z) {
        rjb rjbVar = (rjb) ya3Var;
        sjb sjbVar = (sjb) ab3Var;
        try {
            ByteBuffer byteBuffer = rjbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            vjb vjbVar = this.s;
            if (z) {
                vjbVar.reset();
            }
            ljb s = vjbVar.s(0, limit, array);
            long j = rjbVar.e;
            long j2 = rjbVar.r;
            sjbVar.timeUs = j;
            sjbVar.a = s;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            sjbVar.b = j;
            sjbVar.shouldBeSkipped = false;
            return null;
        } catch (njb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
