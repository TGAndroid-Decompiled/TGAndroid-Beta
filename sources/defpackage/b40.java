package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class b40 {
    public final uz5 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public c40 d;
    public c40 e;
    public boolean f;

    public b40(uz5 uz5Var) {
        this.a = uz5Var;
        c40 c40Var = c40.e;
        this.d = c40Var;
        this.e = c40Var;
        this.f = false;
    }

    public final c40 a(c40 c40Var) {
        if (!c40Var.equals(c40.e)) {
            int i = 0;
            while (true) {
                uz5 uz5Var = this.a;
                if (i < uz5Var.size()) {
                    g40 g40Var = (g40) uz5Var.get(i);
                    c40 g = g40Var.g(c40Var);
                    if (g40Var.isActive()) {
                        nif.q(!g.equals(c40.e));
                        c40Var = g;
                    }
                    i++;
                } else {
                    this.e = c40Var;
                    return c40Var;
                }
            }
        } else {
            throw new f40(c40Var);
        }
    }

    public final void b(e40 e40Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            uz5 uz5Var = this.a;
            if (i >= uz5Var.size()) {
                break;
            }
            g40 g40Var = (g40) uz5Var.get(i);
            g40Var.e(e40Var);
            if (g40Var.isActive()) {
                ?? obj = new Object();
                long j = e40Var.a;
                obj.a = j;
                obj.b = e40Var.b;
                obj.c = e40Var.c;
                obj.a = g40Var.i(j);
                e40Var = obj.a();
                arrayList.add(g40Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((g40) arrayList.get(i2)).d();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return g40.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(g40.a);
        return this.c[c()];
    }

    public final boolean e() {
        if (this.f && ((g40) this.b.get(c())).c() && !this.c[c()].hasRemaining()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b40)) {
            return false;
        }
        uz5 uz5Var = ((b40) obj).a;
        uz5 uz5Var2 = this.a;
        if (uz5Var2.size() != uz5Var.size()) {
            return false;
        }
        for (int i = 0; i < uz5Var2.size(); i++) {
            if (uz5Var2.get(i) != uz5Var.get(i)) {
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
                    g40 g40Var = (g40) arrayList.get(i);
                    if (g40Var.c()) {
                        if (!this.c[i].hasRemaining() && i < c()) {
                            ((g40) arrayList.get(i + 1)).h();
                        }
                    } else {
                        if (i > 0) {
                            byteBuffer2 = this.c[i - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = g40.a;
                        }
                        g40Var.f(byteBuffer2);
                        this.c[i] = g40Var.d();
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
            ((g40) this.b.get(0)).h();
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
            uz5 uz5Var = this.a;
            if (i < uz5Var.size()) {
                g40 g40Var = (g40) uz5Var.get(i);
                g40Var.e(e40.d);
                g40Var.reset();
                i++;
            } else {
                this.b.clear();
                this.c = new ByteBuffer[0];
                c40 c40Var = c40.e;
                this.d = c40Var;
                this.e = c40Var;
                this.f = false;
                return;
            }
        }
    }
}
