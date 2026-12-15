package defpackage;

import java.util.List;
public final class l73 implements cob {
    public static final p61 c = new p61(new y41((byte) 3), ar7.b);
    public final wu5 a;
    public final long[] b;

    public l73(defpackage.fi9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l73.<init>(fi9):void");
    }

    @Override
    public final int b(long j) {
        int b = gmc.b(this.b, j, false);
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
        a7f.f(z);
        return this.b[i];
    }

    @Override
    public final List g(long j) {
        int f = gmc.f(this.b, j, false);
        if (f == -1) {
            uu5 uu5Var = wu5.b;
            return fi9.e;
        }
        return (wu5) this.a.get(f);
    }

    @Override
    public final int h() {
        return this.a.size();
    }
}
