package defpackage;

import java.nio.ByteBuffer;
public final class ne3 extends koa implements zgb {
    public final String r;
    public final ihb s;

    public ne3(String str, ihb ihbVar) {
        super(new ehb[2], new fhb[2]);
        this.r = str;
        q(1024);
        this.s = ihbVar;
    }

    @Override
    public final ba3 f() {
        return new ehb();
    }

    @Override
    public final da3 g() {
        return new poa(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final z93 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final z93 i(ba3 ba3Var, da3 da3Var, boolean z) {
        ehb ehbVar = (ehb) ba3Var;
        fhb fhbVar = (fhb) da3Var;
        try {
            ByteBuffer byteBuffer = ehbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            ihb ihbVar = this.s;
            if (z) {
                ihbVar.reset();
            }
            ygb j = ihbVar.j(0, limit, array);
            long j2 = ehbVar.e;
            long j3 = ehbVar.r;
            fhbVar.timeUs = j2;
            fhbVar.a = j;
            if (j3 != Long.MAX_VALUE) {
                j2 = j3;
            }
            fhbVar.b = j2;
            fhbVar.shouldBeSkipped = false;
            return null;
        } catch (ahb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
