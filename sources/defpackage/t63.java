package defpackage;

import java.util.List;
public final class t63 implements zlb {
    public static final h61 c = new h61(new t41((byte) 3), jp7.b);
    public final ys5 a;
    public final long[] b;

    public t63(defpackage.ig9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t63.<init>(ig9):void");
    }

    @Override
    public final int a(long j) {
        int b = dkc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final long d(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        return this.b[i];
    }

    @Override
    public final List f(long j) {
        int f = dkc.f(this.b, j, false);
        if (f == -1) {
            ws5 ws5Var = ys5.b;
            return ig9.e;
        }
        return (ys5) this.a.get(f);
    }

    @Override
    public final int g() {
        return this.a.size();
    }
}
