package defpackage;

import java.nio.ByteBuffer;
public final class dg3 extends nra implements ekb {
    public final String r;
    public final nkb s;

    public dg3(String str, nkb nkbVar) {
        super(new jkb[2], new kkb[2]);
        this.r = str;
        q(1024);
        this.s = nkbVar;
    }

    @Override
    public final rb3 f() {
        return new jkb();
    }

    @Override
    public final tb3 g() {
        return new sra(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final pb3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final pb3 i(rb3 rb3Var, tb3 tb3Var, boolean z) {
        jkb jkbVar = (jkb) rb3Var;
        kkb kkbVar = (kkb) tb3Var;
        try {
            ByteBuffer byteBuffer = jkbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            nkb nkbVar = this.s;
            if (z) {
                nkbVar.reset();
            }
            dkb s = nkbVar.s(0, limit, array);
            long j = jkbVar.e;
            long j2 = jkbVar.r;
            kkbVar.timeUs = j;
            kkbVar.a = s;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            kkbVar.b = j;
            kkbVar.shouldBeSkipped = false;
            return null;
        } catch (fkb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
