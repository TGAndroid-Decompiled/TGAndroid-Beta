package defpackage;

import java.util.List;
public final class o63 implements vob {
    public static final x61 c = new x61(new h51((byte) 3), qs7.b);
    public final fv5 a;
    public final long[] b;

    public o63(defpackage.gj9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o63.<init>(gj9):void");
    }

    @Override
    public final long G(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        return this.b[i];
    }

    @Override
    public final List V(long j) {
        int f = lbf.f(this.b, j, false);
        if (f == -1) {
            yr4 yr4Var = fv5.b;
            return gj9.e;
        }
        return (fv5) this.a.get(f);
    }

    @Override
    public final int g(long j) {
        int b = lbf.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final int o0() {
        return this.a.size();
    }
}
