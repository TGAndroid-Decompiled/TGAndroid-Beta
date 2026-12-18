package defpackage;

import java.nio.ByteBuffer;
public final class me3 {
    public long a;
    public final c40 b;
    public final tk1 c;
    public final ne3 d;

    public me3(ne3 ne3Var, c40 c40Var, tk1 tk1Var, long j) {
        this.d = ne3Var;
        this.b = c40Var;
        this.a = j;
        this.c = tk1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        boolean z;
        if (j >= this.a) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
