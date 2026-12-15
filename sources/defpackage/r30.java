package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class r30 {
    public final ii9 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public r30(ii9 ii9Var) {
        this.a = ii9Var;
        s30 s30Var = s30.e;
        this.d = false;
    }

    public final int a() {
        return this.c.length - 1;
    }

    public final boolean b() {
        if (this.d && ((w30) this.b.get(a())).a() && !this.c[a()].hasRemaining()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        return !this.b.isEmpty();
    }

    public final void d(ByteBuffer byteBuffer) {
        boolean z;
        ByteBuffer byteBuffer2;
        boolean z2;
        for (boolean z3 = true; z3; z3 = z) {
            z = false;
            for (int i = 0; i <= a(); i++) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    w30 w30Var = (w30) arrayList.get(i);
                    if (w30Var.a()) {
                        if (!this.c[i].hasRemaining() && i < a()) {
                            ((w30) arrayList.get(i + 1)).f();
                        }
                    } else {
                        if (i > 0) {
                            byteBuffer2 = this.c[i - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = w30.a;
                        }
                        w30Var.d(byteBuffer2);
                        this.c[i] = w30Var.b();
                        if (byteBuffer2.remaining() - byteBuffer2.remaining() <= 0 && !this.c[i].hasRemaining()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        z |= z2;
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r30) {
                ii9 ii9Var = ((r30) obj).a;
                ii9 ii9Var2 = this.a;
                if (ii9Var2.d == ii9Var.d) {
                    for (int i = 0; i < ii9Var2.d; i++) {
                        if (ii9Var2.get(i) == ii9Var.get(i)) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
