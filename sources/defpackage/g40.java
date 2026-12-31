package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class g40 {
    public final vr5 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public h40 d;
    public h40 e;
    public boolean f;

    public g40(vr5 vr5Var) {
        this.a = vr5Var;
        h40 h40Var = h40.e;
        this.d = h40Var;
        this.e = h40Var;
        this.f = false;
    }

    public final h40 a(h40 h40Var) {
        if (!h40Var.equals(h40.e)) {
            int i = 0;
            while (true) {
                vr5 vr5Var = this.a;
                if (i < vr5Var.size()) {
                    l40 l40Var = (l40) vr5Var.get(i);
                    h40 h = l40Var.h(h40Var);
                    if (l40Var.isActive()) {
                        a7i.q(!h.equals(h40.e));
                        h40Var = h;
                    }
                    i++;
                } else {
                    this.e = h40Var;
                    return h40Var;
                }
            }
        } else {
            throw new k40(h40Var);
        }
    }

    public final void b(j40 j40Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            vr5 vr5Var = this.a;
            if (i >= vr5Var.size()) {
                break;
            }
            l40 l40Var = (l40) vr5Var.get(i);
            l40Var.f(j40Var);
            if (l40Var.isActive()) {
                ?? obj = new Object();
                long j = j40Var.a;
                obj.a = j;
                obj.b = j40Var.b;
                obj.c = j40Var.c;
                obj.a = l40Var.j(j);
                j40Var = obj.a();
                arrayList.add(l40Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((l40) arrayList.get(i2)).e();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return l40.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(l40.a);
        return this.c[c()];
    }

    public final boolean e() {
        if (this.f && ((l40) this.b.get(c())).d() && !this.c[c()].hasRemaining()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g40)) {
            return false;
        }
        vr5 vr5Var = ((g40) obj).a;
        vr5 vr5Var2 = this.a;
        if (vr5Var2.size() != vr5Var.size()) {
            return false;
        }
        for (int i = 0; i < vr5Var2.size(); i++) {
            if (vr5Var2.get(i) != vr5Var.get(i)) {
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
                    l40 l40Var = (l40) arrayList.get(i);
                    if (l40Var.d()) {
                        if (!this.c[i].hasRemaining() && i < c()) {
                            ((l40) arrayList.get(i + 1)).i();
                        }
                    } else {
                        if (i > 0) {
                            byteBuffer2 = this.c[i - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = l40.a;
                        }
                        l40Var.g(byteBuffer2);
                        this.c[i] = l40Var.e();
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
            ((l40) this.b.get(0)).i();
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
            vr5 vr5Var = this.a;
            if (i < vr5Var.size()) {
                l40 l40Var = (l40) vr5Var.get(i);
                l40Var.f(j40.d);
                l40Var.reset();
                i++;
            } else {
                this.b.clear();
                this.c = new ByteBuffer[0];
                h40 h40Var = h40.e;
                this.d = h40Var;
                this.e = h40Var;
                this.f = false;
                return;
            }
        }
    }
}
