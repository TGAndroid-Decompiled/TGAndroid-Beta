package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
public final class c50 {
    public final b16 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public d50 d;
    public d50 e;
    public boolean f;

    public c50(b16 b16Var) {
        this.a = b16Var;
        d50 d50Var = d50.e;
        this.d = d50Var;
        this.e = d50Var;
        this.f = false;
    }

    public final d50 a(d50 d50Var) {
        if (!d50Var.equals(d50.e)) {
            int i = 0;
            while (true) {
                b16 b16Var = this.a;
                if (i < b16Var.size()) {
                    h50 h50Var = (h50) b16Var.get(i);
                    d50 g = h50Var.g(d50Var);
                    if (h50Var.isActive()) {
                        alf.q(!g.equals(d50.e));
                        d50Var = g;
                    }
                    i++;
                } else {
                    this.e = d50Var;
                    return d50Var;
                }
            }
        } else {
            throw new g50(d50Var);
        }
    }

    public final void b(f50 f50Var) {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = this.e;
        this.f = false;
        int i = 0;
        while (true) {
            b16 b16Var = this.a;
            if (i >= b16Var.size()) {
                break;
            }
            h50 h50Var = (h50) b16Var.get(i);
            h50Var.e(f50Var);
            if (h50Var.isActive()) {
                ?? obj = new Object();
                long j = f50Var.a;
                obj.a = j;
                obj.b = f50Var.b;
                obj.c = f50Var.c;
                obj.a = h50Var.i(j);
                f50Var = obj.a();
                arrayList.add(h50Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= c(); i2++) {
            this.c[i2] = ((h50) arrayList.get(i2)).d();
        }
    }

    public final int c() {
        return this.c.length - 1;
    }

    public final ByteBuffer d() {
        if (!f()) {
            return h50.a;
        }
        ByteBuffer byteBuffer = this.c[c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        g(h50.a);
        return this.c[c()];
    }

    public final boolean e() {
        if (this.f && ((h50) this.b.get(c())).c() && !this.c[c()].hasRemaining()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c50)) {
            return false;
        }
        b16 b16Var = ((c50) obj).a;
        b16 b16Var2 = this.a;
        if (b16Var2.size() != b16Var.size()) {
            return false;
        }
        for (int i = 0; i < b16Var2.size(); i++) {
            if (b16Var2.get(i) != b16Var.get(i)) {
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
                    h50 h50Var = (h50) arrayList.get(i);
                    if (h50Var.c()) {
                        if (!this.c[i].hasRemaining() && i < c()) {
                            ((h50) arrayList.get(i + 1)).h();
                        }
                    } else {
                        if (i > 0) {
                            byteBuffer2 = this.c[i - 1];
                        } else if (byteBuffer.hasRemaining()) {
                            byteBuffer2 = byteBuffer;
                        } else {
                            byteBuffer2 = h50.a;
                        }
                        h50Var.f(byteBuffer2);
                        this.c[i] = h50Var.d();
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
            ((h50) this.b.get(0)).h();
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
            b16 b16Var = this.a;
            if (i < b16Var.size()) {
                h50 h50Var = (h50) b16Var.get(i);
                h50Var.e(f50.d);
                h50Var.reset();
                i++;
            } else {
                this.b.clear();
                this.c = new ByteBuffer[0];
                d50 d50Var = d50.e;
                this.d = d50Var;
                this.e = d50Var;
                this.f = false;
                return;
            }
        }
    }
}
