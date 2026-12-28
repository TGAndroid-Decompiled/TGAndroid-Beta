package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class l40 {
    public final dv5 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public m40 d;
    public m40 e;
    public boolean f;

    public l40(dv5 dv5Var) {
        this.a = dv5Var;
        m40 m40Var = m40.e;
        this.d = m40Var;
        this.e = m40Var;
        this.f = false;
    }

    public final m40 a(m40 m40Var) {
        if (!m40Var.equals(m40.e)) {
            int i = 0;
            while (true) {
                dv5 dv5Var = this.a;
                if (i < dv5Var.size()) {
                    q40 q40Var = (q40) dv5Var.get(i);
                    m40 g = q40Var.g(m40Var);
                    if (q40Var.isActive()) {
                        evh.q(!g.equals(m40.e));
                        m40Var = g;
                    }
                    i++;
                } else {
                    this.e = m40Var;
                    return m40Var;
                }
            }
        } else {
            throw new p40(m40Var);
        }
    }

    public final void b(o40 o40Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            dv5 dv5Var = this.a;
            if (i >= dv5Var.size()) {
                break;
            }
            q40 q40Var = (q40) dv5Var.get(i);
            q40Var.e(o40Var);
            if (q40Var.isActive()) {
                ?? obj = new Object();
                long j = o40Var.a;
                obj.a = j;
                obj.b = o40Var.b;
                obj.c = o40Var.c;
                obj.a = q40Var.i(j);
                o40Var = obj.a();
                arrayList.add(q40Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((q40) arrayList.get(i2)).d();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return q40.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(q40.a);
        return this.c[c()];
    }

    public final boolean e() {
        if (this.f && ((q40) this.b.get(c())).c() && !this.c[c()].hasRemaining()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l40)) {
            return false;
        }
        dv5 dv5Var = ((l40) obj).a;
        dv5 dv5Var2 = this.a;
        if (dv5Var2.size() != dv5Var.size()) {
            return false;
        }
        for (int i = 0; i < dv5Var2.size(); i++) {
            if (dv5Var2.get(i) != dv5Var.get(i)) {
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
                    q40 q40Var = (q40) arrayList.get(i);
                    if (q40Var.c()) {
                        if (!this.c[i].hasRemaining() && i < c()) {
                            ((q40) arrayList.get(i + 1)).h();
                        }
                    } else {
                        if (i > 0) {
                            byteBuffer2 = this.c[i - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = q40.a;
                        }
                        q40Var.f(byteBuffer2);
                        this.c[i] = q40Var.d();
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
            ((q40) this.b.get(0)).h();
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
            dv5 dv5Var = this.a;
            if (i < dv5Var.size()) {
                q40 q40Var = (q40) dv5Var.get(i);
                q40Var.e(o40.d);
                q40Var.reset();
                i++;
            } else {
                this.b.clear();
                this.c = new ByteBuffer[0];
                m40 m40Var = m40.e;
                this.d = m40Var;
                this.e = m40Var;
                this.f = false;
                return;
            }
        }
    }
}
