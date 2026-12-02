package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class h30 {
    public final te9 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public h30(te9 te9Var) {
        this.a = te9Var;
        i30 i30Var = i30.e;
        this.d = false;
    }

    public final int a() {
        return this.c.length - 1;
    }

    public final boolean b() {
        if (this.d && ((m30) this.b.get(a())).a() && !this.c[a()].hasRemaining()) {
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
                    m30 m30Var = (m30) arrayList.get(i);
                    if (m30Var.a()) {
                        if (!this.c[i].hasRemaining() && i < a()) {
                            ((m30) arrayList.get(i + 1)).f();
                        }
                    } else {
                        if (i > 0) {
                            byteBuffer2 = this.c[i - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = m30.a;
                        }
                        m30Var.d(byteBuffer2);
                        this.c[i] = m30Var.b();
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
            if (obj instanceof h30) {
                te9 te9Var = ((h30) obj).a;
                te9 te9Var2 = this.a;
                if (te9Var2.d == te9Var.d) {
                    for (int i = 0; i < te9Var2.d; i++) {
                        if (te9Var2.get(i) == te9Var.get(i)) {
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
