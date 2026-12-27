package defpackage;

import java.nio.ByteBuffer;
public final class if3 {
    public long a;
    public final b50 b;
    public final ml1 c;
    public final jf3 d;

    public if3(jf3 jf3Var, b50 b50Var, ml1 ml1Var, long j) {
        this.d = jf3Var;
        this.b = b50Var;
        this.a = j;
        this.c = ml1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        boolean z;
        if (j >= this.a) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
