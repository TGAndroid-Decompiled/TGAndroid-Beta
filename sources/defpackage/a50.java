package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class a50 {
    public final t06 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public b50 d;
    public b50 e;
    public boolean f;

    public a50(t06 t06Var) {
        this.a = t06Var;
        b50 b50Var = b50.e;
        this.d = b50Var;
        this.e = b50Var;
        this.f = false;
    }

    public final b50 a(b50 b50Var) {
        if (!b50Var.equals(b50.e)) {
            int i = 0;
            while (true) {
                t06 t06Var = this.a;
                if (i < t06Var.size()) {
                    f50 f50Var = (f50) t06Var.get(i);
                    b50 g = f50Var.g(b50Var);
                    if (f50Var.isActive()) {
                        i4h.q(!g.equals(b50.e));
                        b50Var = g;
                    }
                    i++;
                } else {
                    this.e = b50Var;
                    return b50Var;
                }
            }
        } else {
            throw new e50(b50Var);
        }
    }

    public final void b(d50 d50Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            t06 t06Var = this.a;
            if (i >= t06Var.size()) {
                break;
            }
            f50 f50Var = (f50) t06Var.get(i);
            f50Var.e(d50Var);
            if (f50Var.isActive()) {
                ?? obj = new Object();
                long j = d50Var.a;
                obj.a = j;
                obj.b = d50Var.b;
                obj.c = d50Var.c;
                obj.a = f50Var.i(j);
                d50Var = obj.a();
                arrayList.add(f50Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((f50) arrayList.get(i2)).d();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return f50.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(f50.a);
        return this.c[c()];
    }

    public final boolean e() {
        if (this.f && ((f50) this.b.get(c())).c() && !this.c[c()].hasRemaining()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a50)) {
            return false;
        }
        t06 t06Var = ((a50) obj).a;
        t06 t06Var2 = this.a;
        if (t06Var2.size() != t06Var.size()) {
            return false;
        }
        for (int i = 0; i < t06Var2.size(); i++) {
            if (t06Var2.get(i) != t06Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final boolean f() {
        return !this.b.isEmpty();
    }

    public final void g(ByteBuffer byteBuffer) {
        boolean z;
        ByteBuffer byteBuffer2;
        boolean z2;
        for (boolean z3 = true; z3; z3 = z) {
            z = false;
            for (int i = 0; i <= c(); i++) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    f50 f50Var = (f50) arrayList.get(i);
                    if (f50Var.c()) {
                        if (!this.c[i].hasRemaining() && i < c()) {
                            ((f50) arrayList.get(i + 1)).h();
                        }
                    } else {
                        if (i > 0) {
                            byteBuffer2 = this.c[i - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = f50.a;
                        }
                        f50Var.f(byteBuffer2);
                        this.c[i] = f50Var.d();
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

    public final void h() {
        if (f() && !this.f) {
            this.f = true;
            ((f50) this.b.get(0)).h();
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i(ByteBuffer byteBuffer) {
        if (f() && !this.f) {
            g(byteBuffer);
        }
    }

    public final void j() {
        int i = 0;
        while (true) {
            t06 t06Var = this.a;
            if (i < t06Var.size()) {
                f50 f50Var = (f50) t06Var.get(i);
                f50Var.e(d50.d);
                f50Var.reset();
                i++;
            } else {
                this.b.clear();
                this.c = new ByteBuffer[0];
                b50 b50Var = b50.e;
                this.d = b50Var;
                this.e = b50Var;
                this.f = false;
                return;
            }
        }
    }
}
