package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class u20 {
    public final zd9 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public u20(zd9 zd9Var) {
        this.a = zd9Var;
        v20 v20Var = v20.e;
        this.d = false;
    }

    public final int a() {
        return this.c.length - 1;
    }

    public final boolean b() {
        if (this.d && ((z20) this.b.get(a())).a() && !this.c[a()].hasRemaining()) {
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
                    z20 z20Var = (z20) arrayList.get(i);
                    if (z20Var.a()) {
                        if (!this.c[i].hasRemaining() && i < a()) {
                            ((z20) arrayList.get(i + 1)).f();
                        }
                    } else {
                        if (i > 0) {
                            byteBuffer2 = this.c[i - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = z20.a;
                        }
                        z20Var.d(byteBuffer2);
                        this.c[i] = z20Var.b();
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
            if (obj instanceof u20) {
                zd9 zd9Var = ((u20) obj).a;
                zd9 zd9Var2 = this.a;
                if (zd9Var2.d == zd9Var.d) {
                    for (int i = 0; i < zd9Var2.d; i++) {
                        if (zd9Var2.get(i) == zd9Var.get(i)) {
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
