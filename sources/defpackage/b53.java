package defpackage;

import java.util.List;
public final class b53 implements fib {
    public static final e51 c = new e51(new q31((byte) 3), cn7.b);
    public final sq5 a;
    public final long[] b;

    public b53(defpackage.yc9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b53.<init>(yc9):void");
    }

    @Override
    public final int b(long j) {
        int b = egc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final long i(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        return this.b[i];
    }

    @Override
    public final List m(long j) {
        int f = egc.f(this.b, j, false);
        if (f == -1) {
            qq5 qq5Var = sq5.b;
            return yc9.e;
        }
        return (sq5) this.a.get(f);
    }

    @Override
    public final int q() {
        return this.a.size();
    }
}
