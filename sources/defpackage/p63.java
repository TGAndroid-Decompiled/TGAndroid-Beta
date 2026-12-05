package defpackage;

import java.util.List;
public final class p63 implements rlb {
    public static final c61 c = new c61(new o41((byte) 3), dp7.b);
    public final rs5 a;
    public final long[] b;

    public p63(defpackage.yf9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p63.<init>(yf9):void");
    }

    @Override
    public final int h(long j) {
        int b = wjc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final long k(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        return this.b[i];
    }

    @Override
    public final List p(long j) {
        int f = wjc.f(this.b, j, false);
        if (f == -1) {
            ps5 ps5Var = rs5.b;
            return yf9.e;
        }
        return (rs5) this.a.get(f);
    }

    @Override
    public final int y() {
        return this.a.size();
    }
}
