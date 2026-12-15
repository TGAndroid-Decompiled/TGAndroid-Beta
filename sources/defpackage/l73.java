package defpackage;

import java.util.List;
public final class l73 implements mob {
    public static final p61 c = new p61(new y41((byte) 3), er7.b);
    public final zu5 a;
    public final long[] b;

    public l73(defpackage.ji9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l73.<init>(ji9):void");
    }

    @Override
    public final int b(long j) {
        int b = pmc.b(this.b, j, false);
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
        m7f.f(z);
        return this.b[i];
    }

    @Override
    public final List g(long j) {
        int f = pmc.f(this.b, j, false);
        if (f == -1) {
            xu5 xu5Var = zu5.b;
            return ji9.e;
        }
        return (zu5) this.a.get(f);
    }

    @Override
    public final int h() {
        return this.a.size();
    }
}
