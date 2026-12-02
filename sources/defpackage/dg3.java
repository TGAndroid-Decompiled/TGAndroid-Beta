package defpackage;

import java.nio.ByteBuffer;
public final class dg3 extends ora implements fkb {
    public final String r;
    public final okb s;

    public dg3(String str, okb okbVar) {
        super(new kkb[2], new lkb[2]);
        this.r = str;
        q(1024);
        this.s = okbVar;
    }

    @Override
    public final rb3 f() {
        return new kkb();
    }

    @Override
    public final tb3 g() {
        return new tra(this);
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
        kkb kkbVar = (kkb) rb3Var;
        lkb lkbVar = (lkb) tb3Var;
        try {
            ByteBuffer byteBuffer = kkbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            okb okbVar = this.s;
            if (z) {
                okbVar.reset();
            }
            ekb s = okbVar.s(0, limit, array);
            long j = kkbVar.e;
            long j2 = kkbVar.r;
            lkbVar.timeUs = j;
            lkbVar.a = s;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            lkbVar.b = j;
            lkbVar.shouldBeSkipped = false;
            return null;
        } catch (gkb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
