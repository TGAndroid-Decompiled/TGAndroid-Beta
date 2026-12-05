package defpackage;

import java.nio.ByteBuffer;
public final class dg3 extends ata implements slb {
    public final String r;
    public final bmb s;

    public dg3(String str, bmb bmbVar) {
        super(new xlb[2], new ylb[2]);
        this.r = str;
        q(1024);
        this.s = bmbVar;
    }

    @Override
    public final rb3 f() {
        return new xlb();
    }

    @Override
    public final tb3 g() {
        return new fta(this);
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
        xlb xlbVar = (xlb) rb3Var;
        ylb ylbVar = (ylb) tb3Var;
        try {
            ByteBuffer byteBuffer = xlbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            bmb bmbVar = this.s;
            if (z) {
                bmbVar.reset();
            }
            rlb l = bmbVar.l(0, limit, array);
            long j = xlbVar.e;
            long j2 = xlbVar.r;
            ylbVar.timeUs = j;
            ylbVar.a = l;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            ylbVar.b = j;
            ylbVar.shouldBeSkipped = false;
            return null;
        } catch (tlb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
