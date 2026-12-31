package defpackage;

import org.telegram.ui.ActionBar.e;
public final class pq1 implements Runnable {
    public final byte a;
    public final qq1 b;
    public final int c;
    public final boolean d;
    public final c99 e;
    public final float f;
    public final float h;
    public final p99 n;

    public pq1(qq1 qq1Var, int i, boolean z, c99 c99Var, float f, float f2, p99 p99Var, byte b) {
        this.a = b;
        this.b = qq1Var;
        this.c = i;
        this.d = z;
        this.e = c99Var;
        this.f = f;
        this.h = f2;
        this.n = p99Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                pm.i3(new pq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                wu1 wu1Var = this.b.s;
                bh0 U6 = wu1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) wu1Var).currentAccount;
                    l99.d(wu1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    l99.f();
                    return;
                }
                return;
        }
    }
}
