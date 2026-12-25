package defpackage;

import java.nio.ByteBuffer;
public final class of3 {
    public long a;
    public final d50 b;
    public final ql1 c;
    public final pf3 d;

    public of3(pf3 pf3Var, d50 d50Var, ql1 ql1Var, long j) {
        this.d = pf3Var;
        this.b = d50Var;
        this.a = j;
        this.c = ql1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        boolean z;
        if (j >= this.a) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
