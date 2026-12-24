package defpackage;

import java.util.List;
public final class g73 implements vqb {
    public static final m61 c = new m61(new v41((byte) 3), is7.b);
    public final lv5 a;
    public final long[] b;

    public g73(defpackage.gk9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g73.<init>(gk9):void");
    }

    @Override
    public final int a(long j) {
        int b = spc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final long e(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        vaf.f(z);
        return this.b[i];
    }

    @Override
    public final List f(long j) {
        int f = spc.f(this.b, j, false);
        if (f == -1) {
            jv5 jv5Var = lv5.b;
            return gk9.e;
        }
        return (lv5) this.a.get(f);
    }

    @Override
    public final int g() {
        return this.a.size();
    }
}
