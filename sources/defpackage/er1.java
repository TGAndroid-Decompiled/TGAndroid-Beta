package defpackage;

import org.telegram.ui.ActionBar.e;
public final class er1 implements Runnable {
    public final byte a;
    public final fr1 b;
    public final int c;
    public final boolean d;
    public final ib9 e;
    public final float f;
    public final float h;
    public final wb9 n;

    public er1(fr1 fr1Var, int i, boolean z, ib9 ib9Var, float f, float f2, wb9 wb9Var, byte b) {
        this.a = b;
        this.b = fr1Var;
        this.c = i;
        this.d = z;
        this.e = ib9Var;
        this.f = f;
        this.h = f2;
        this.n = wb9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                ul.f3(new er1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                gw1 gw1Var = this.b.s;
                mg0 L6 = gw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) gw1Var).currentAccount;
                    sb9.d(gw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    sb9.f();
                    return;
                }
                return;
        }
    }
}
