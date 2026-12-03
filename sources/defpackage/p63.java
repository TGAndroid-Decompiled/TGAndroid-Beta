package defpackage;

import java.util.List;
public final class p63 implements dkb {
    public static final b61 c = new b61(new n41((byte) 3), ro7.b);
    public final is5 a;
    public final long[] b;

    public p63(defpackage.se9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p63.<init>(se9):void");
    }

    @Override
    public final int a(long j) {
        int b = gic.b(this.b, j, false);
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
        int f = gic.f(this.b, j, false);
        if (f == -1) {
            gs5 gs5Var = is5.b;
            return se9.e;
        }
        return (is5) this.a.get(f);
    }

    @Override
    public final int g() {
        return this.a.size();
    }
}
