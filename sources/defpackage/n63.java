package defpackage;

import java.util.List;
public final class n63 implements nmb {
    public static final w61 c = new w61(new g51((byte) 3), lr7.b);
    public final dv5 a;
    public final long[] b;

    public n63(defpackage.oh9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n63.<init>(oh9):void");
    }

    @Override
    public final long G(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        return this.b[i];
    }

    @Override
    public final List S(long j) {
        int f = t7f.f(this.b, j, false);
        if (f == -1) {
            xr4 xr4Var = dv5.b;
            return oh9.e;
        }
        return (dv5) this.a.get(f);
    }

    @Override
    public final int g(long j) {
        int b = t7f.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final int n0() {
        return this.a.size();
    }
}
