package defpackage;

import java.nio.ByteBuffer;
public final class oh3 extends bua implements omb {
    public final String r;
    public final xmb s;

    public oh3(String str, xmb xmbVar) {
        super(new tmb[2], new umb[2]);
        this.r = str;
        q(1024);
        this.s = xmbVar;
    }

    @Override
    public final wb3 f() {
        return new tmb();
    }

    @Override
    public final yb3 g() {
        return new gua(this);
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
        tmb tmbVar = (tmb) wb3Var;
        umb umbVar = (umb) yb3Var;
        try {
            ByteBuffer byteBuffer = tmbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            xmb xmbVar = this.s;
            if (z) {
                xmbVar.reset();
            }
            nmb q = xmbVar.q(0, limit, array);
            long j = tmbVar.e;
            long j2 = tmbVar.r;
            umbVar.timeUs = j;
            umbVar.a = q;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            umbVar.b = j;
            umbVar.shouldBeSkipped = false;
            return null;
        } catch (pmb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
