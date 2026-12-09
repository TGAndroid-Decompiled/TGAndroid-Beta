package defpackage;

import java.nio.ByteBuffer;
public final class og3 extends kua implements wmb {
    public final String r;
    public final fnb s;

    public og3(String str, fnb fnbVar) {
        super(new bnb[2], new cnb[2]);
        this.r = str;
        q(1024);
        this.s = fnbVar;
    }

    @Override
    public final bc3 f() {
        return new bnb();
    }

    @Override
    public final dc3 g() {
        return new pua(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final zb3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final zb3 i(bc3 bc3Var, dc3 dc3Var, boolean z) {
        bnb bnbVar = (bnb) bc3Var;
        cnb cnbVar = (cnb) dc3Var;
        try {
            ByteBuffer byteBuffer = bnbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            fnb fnbVar = this.s;
            if (z) {
                fnbVar.reset();
            }
            vmb h = fnbVar.h(0, limit, array);
            long j = bnbVar.e;
            long j2 = bnbVar.r;
            cnbVar.timeUs = j;
            cnbVar.a = h;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            cnbVar.b = j;
            cnbVar.shouldBeSkipped = false;
            return null;
        } catch (xmb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
