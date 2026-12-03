package defpackage;

import java.util.List;
public final class q63 implements ekb {
    public static final c61 c = new c61(new o41((byte) 3), so7.b);
    public final ks5 a;
    public final long[] b;

    public q63(defpackage.te9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q63.<init>(te9):void");
    }

    @Override
    public final int a(long j) {
        int b = hic.b(this.b, j, false);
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
        v2f.f(z);
        return this.b[i];
    }

    @Override
    public final List f(long j) {
        int f = hic.f(this.b, j, false);
        if (f == -1) {
            is5 is5Var = ks5.b;
            return te9.e;
        }
        return (ks5) this.a.get(f);
    }

    @Override
    public final int g() {
        return this.a.size();
    }
}
