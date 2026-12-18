package defpackage;

import java.util.List;
public final class o83 implements owb {
    public static final g71 c = new g71(new p51((byte) 3), jx7.b);
    public final uz5 a;
    public final long[] b;

    public o83(defpackage.hp9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o83.<init>(hp9):void");
    }

    @Override
    public final int a(long j) {
        int b = ovc.b(this.b, j, false);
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
        nif.f(z);
        return this.b[i];
    }

    @Override
    public final List h(long j) {
        int f = ovc.f(this.b, j, false);
        if (f == -1) {
            xu4 xu4Var = uz5.b;
            return hp9.e;
        }
        return (uz5) this.a.get(f);
    }

    @Override
    public final int l() {
        return this.a.size();
    }
}
