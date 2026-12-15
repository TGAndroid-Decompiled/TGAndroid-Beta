package defpackage;

import java.util.List;
public final class l73 implements oob {
    public static final p61 c = new p61(new y41((byte) 3), gr7.b);
    public final bv5 a;
    public final long[] b;

    public l73(defpackage.li9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l73.<init>(li9):void");
    }

    @Override
    public final int b(long j) {
        int b = smc.b(this.b, j, false);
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
        o7f.f(z);
        return this.b[i];
    }

    @Override
    public final List g(long j) {
        int f = smc.f(this.b, j, false);
        if (f == -1) {
            zu5 zu5Var = bv5.b;
            return li9.e;
        }
        return (bv5) this.a.get(f);
    }

    @Override
    public final int h() {
        return this.a.size();
    }
}
