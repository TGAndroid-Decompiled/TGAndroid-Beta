package defpackage;

import java.nio.ByteBuffer;
public final class sk3 extends j5b implements qyb {
    public final String r;
    public final azb s;

    public sk3(String str, azb azbVar) {
        super(new vyb[2], new wyb[2]);
        this.r = str;
        q(1024);
        this.s = azbVar;
    }

    @Override
    public final bf3 f() {
        return new vyb();
    }

    @Override
    public final df3 g() {
        return new o5b(this);
    }

    @Override
    public final String getName() {
        return this.r;
    }

    @Override
    public final ze3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    @Override
    public final ze3 i(bf3 bf3Var, df3 df3Var, boolean z) {
        vyb vybVar = (vyb) bf3Var;
        wyb wybVar = (wyb) df3Var;
        try {
            ByteBuffer byteBuffer = vybVar.c;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            azb azbVar = this.s;
            if (z) {
                azbVar.reset();
            }
            pyb j = azbVar.j(0, limit, array);
            long j2 = vybVar.e;
            long j3 = vybVar.r;
            wybVar.timeUs = j2;
            wybVar.a = j;
            if (j3 != Long.MAX_VALUE) {
                j2 = j3;
            }
            wybVar.b = j2;
            wybVar.shouldBeSkipped = false;
            return null;
        } catch (ryb e) {
            return e;
        }
    }

    @Override
    public final void b(long j) {
    }
}
