package defpackage;

import java.util.List;
public final class q93 implements kxb {
    public static final e81 c = new e81(new n61((byte) 3), gy7.b);
    public final x06 a;
    public final long[] b;

    public q93(defpackage.zp9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q93.<init>(zp9):void");
    }

    @Override
    public final int d(long j) {
        int b = swc.b(this.b, j, false);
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
        tjf.f(z);
        return this.b[i];
    }

    @Override
    public final List p(long j) {
        int f = swc.f(this.b, j, false);
        if (f == -1) {
            zv4 zv4Var = x06.b;
            return zp9.e;
        }
        return (x06) this.a.get(f);
    }

    @Override
    public final int q() {
        return this.a.size();
    }
}
