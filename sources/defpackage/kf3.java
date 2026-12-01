package defpackage;

import java.nio.ByteBuffer;
public final class kf3 extends xqa implements ljb {
    public final String r;
    public final ujb s;

    public kf3(String str, ujb ujbVar) {
        super(new qjb[2], new rjb[2]);
        this.r = str;
        q(1024);
        this.s = ujbVar;
    }

    @Override
    public final ya3 f() {
        return new qjb();
    }

    @Override
    public final ab3 g() {
        return new cra(this);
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
        qjb qjbVar = (qjb) ya3Var;
        rjb rjbVar = (rjb) ab3Var;
        try {
            ByteBuffer byteBuffer = qjbVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            ujb ujbVar = this.s;
            if (z) {
                ujbVar.reset();
            }
            kjb s = ujbVar.s(0, limit, array);
            long j = qjbVar.e;
            long j2 = qjbVar.r;
            rjbVar.timeUs = j;
            rjbVar.a = s;
            if (j2 != Long.MAX_VALUE) {
                j = j2;
            }
            rjbVar.b = j;
            rjbVar.shouldBeSkipped = false;
            return null;
        } catch (mjb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
