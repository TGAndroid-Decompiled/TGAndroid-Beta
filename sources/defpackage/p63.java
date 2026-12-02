package defpackage;

import java.util.List;
public final class p63 implements ekb {
    public static final b61 c = new b61(new n41((byte) 3), so7.b);
    public final js5 a;
    public final long[] b;

    public p63(defpackage.te9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p63.<init>(te9):void");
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
        w2f.f(z);
        return this.b[i];
    }

    @Override
    public final List f(long j) {
        int f = hic.f(this.b, j, false);
        if (f == -1) {
            hs5 hs5Var = js5.b;
            return te9.e;
        }
        return (js5) this.a.get(f);
    }

    @Override
    public final int g() {
        return this.a.size();
    }
}
