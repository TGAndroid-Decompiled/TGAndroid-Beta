package defpackage;

import java.util.List;
public final class s93 implements pyb {
    public static final g81 c = new g81(new p61((byte) 3), uy7.b);
    public final b16 a;
    public final long[] b;

    public s93(defpackage.zq9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s93.<init>(zq9):void");
    }

    @Override
    public final int d(long j) {
        int b = ayc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final long j(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        return this.b[i];
    }

    @Override
    public final List p(long j) {
        int f = ayc.f(this.b, j, false);
        if (f == -1) {
            bw4 bw4Var = b16.b;
            return zq9.e;
        }
        return (b16) this.a.get(f);
    }

    @Override
    public final int q() {
        return this.a.size();
    }
}
