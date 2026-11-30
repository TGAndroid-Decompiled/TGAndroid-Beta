package defpackage;

import java.nio.ByteBuffer;
public final class qe3 extends rpa implements gib {
    public final String r;
    public final pib s;

    public qe3(String str, pib pibVar) {
        super(new lib[2], new mib[2]);
        this.r = str;
        q(1024);
        this.s = pibVar;
    }

    @Override
    public final ea3 f() {
        return new lib();
    }

    @Override
    public final ga3 g() {
        return new wpa(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final ca3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final ca3 i(ea3 ea3Var, ga3 ga3Var, boolean z) {
        lib libVar = (lib) ea3Var;
        mib mibVar = (mib) ga3Var;
        try {
            ByteBuffer byteBuffer = libVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            pib pibVar = this.s;
            if (z) {
                pibVar.reset();
            }
            fib e = pibVar.e(0, limit, array);
            long j = libVar.e;
            long j2 = libVar.r;
            mibVar.timeUs = j;
            mibVar.a = e;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            mibVar.b = j;
            mibVar.shouldBeSkipped = false;
            return null;
        } catch (hib e2) {
            return e2;
        }
    }

    @Override
    public final void b(long j) {
    }
}
