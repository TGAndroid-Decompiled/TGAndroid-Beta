package defpackage;

import java.nio.ByteBuffer;
public final class jg3 extends nta implements amb {
    public final String r;
    public final jmb s;

    public jg3(String str, jmb jmbVar) {
        super(new fmb[2], new gmb[2]);
        this.r = str;
        q(1024);
        this.s = jmbVar;
    }

    @Override
    public final wb3 f() {
        return new fmb();
    }

    @Override
    public final yb3 g() {
        return new sta(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final ub3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final ub3 i(wb3 wb3Var, yb3 yb3Var, boolean z) {
        fmb fmbVar = (fmb) wb3Var;
        gmb gmbVar = (gmb) yb3Var;
        try {
            ByteBuffer byteBuffer = fmbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            jmb jmbVar = this.s;
            if (z) {
                jmbVar.reset();
            }
            zlb o = jmbVar.o(0, limit, array);
            long j = fmbVar.e;
            long j2 = fmbVar.r;
            gmbVar.timeUs = j;
            gmbVar.a = o;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            gmbVar.b = j;
            gmbVar.shouldBeSkipped = false;
            return null;
        } catch (bmb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
