package defpackage;

import java.util.List;
public final class j93 implements jyb {
    public static final a81 c = new a81(new j61((byte) 3), ry7.b);
    public final t06 a;
    public final long[] b;

    public j93(defpackage.tq9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j93.<init>(tq9):void");
    }

    @Override
    public final List C(long j) {
        int f = ghe.f(this.b, j, false);
        if (f == -1) {
            vv4 vv4Var = t06.b;
            return tq9.e;
        }
        return (t06) this.a.get(f);
    }

    @Override
    public final int Q() {
        return this.a.size();
    }

    @Override
    public final int d(long j) {
        int b = ghe.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final long u(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        return this.b[i];
    }
}
