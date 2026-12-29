package defpackage;

import java.nio.ByteBuffer;
public final class mc3 {
    public long a;
    public final m40 b;
    public final ck1 c;
    public final nc3 d;

    public mc3(nc3 nc3Var, m40 m40Var, ck1 ck1Var, long j) {
        this.d = nc3Var;
        this.b = m40Var;
        this.a = j;
        this.c = ck1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        boolean z;
        if (j >= this.a) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
