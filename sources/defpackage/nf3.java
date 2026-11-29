package defpackage;

import java.nio.ByteBuffer;
public final class nf3 extends soa implements jhb {
    public final String r;
    public final shb s;

    public nf3(String str, shb shbVar) {
        super(new ohb[2], new phb[2]);
        this.r = str;
        q(1024);
        this.s = shbVar;
    }

    @Override
    public final ab3 f() {
        return new ohb();
    }

    @Override
    public final cb3 g() {
        return new xoa(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final ya3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final ya3 i(ab3 ab3Var, cb3 cb3Var, boolean z) {
        ohb ohbVar = (ohb) ab3Var;
        phb phbVar = (phb) cb3Var;
        try {
            ByteBuffer byteBuffer = ohbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            shb shbVar = this.s;
            if (z) {
                shbVar.reset();
            }
            ihb l = shbVar.l(0, limit, array);
            long j = ohbVar.e;
            long j2 = ohbVar.r;
            phbVar.timeUs = j;
            phbVar.a = l;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            phbVar.b = j;
            phbVar.shouldBeSkipped = false;
            return null;
        } catch (khb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
