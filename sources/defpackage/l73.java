package defpackage;

import java.util.List;
public final class l73 implements job {
    public static final p61 c = new p61(new y41((byte) 3), dr7.b);
    public final yu5 a;
    public final long[] b;

    public l73(defpackage.ii9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l73.<init>(ii9):void");
    }

    @Override
    public final int b(long j) {
        int b = nmc.b(this.b, j, false);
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
        k7f.f(z);
        return this.b[i];
    }

    @Override
    public final List g(long j) {
        int f = nmc.f(this.b, j, false);
        if (f == -1) {
            wu5 wu5Var = yu5.b;
            return ii9.e;
        }
        return (yu5) this.a.get(f);
    }

    @Override
    public final int h() {
        return this.a.size();
    }
}
