package defpackage;

import java.nio.ByteBuffer;
public final class qf3 {
    public long a;
    public final d50 b;
    public final sl1 c;
    public final rf3 d;

    public qf3(rf3 rf3Var, d50 d50Var, sl1 sl1Var, long j) {
        this.d = rf3Var;
        this.b = d50Var;
        this.a = j;
        this.c = sl1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        boolean z;
        if (j >= this.a) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
