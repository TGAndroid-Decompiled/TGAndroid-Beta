package defpackage;

import java.nio.ByteBuffer;
public final class lc3 {
    public long a;
    public final m40 b;
    public final bk1 c;
    public final mc3 d;

    public lc3(mc3 mc3Var, m40 m40Var, bk1 bk1Var, long j) {
        this.d = mc3Var;
        this.b = m40Var;
        this.a = j;
        this.c = bk1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        boolean z;
        if (j >= this.a) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
