package defpackage;

import org.telegram.ui.ActionBar.e;
public final class gr1 implements Runnable {
    public final byte a;
    public final hr1 b;
    public final int c;
    public final boolean d;
    public final vc9 e;
    public final float f;
    public final float h;
    public final id9 n;

    public gr1(hr1 hr1Var, int i, boolean z, vc9 vc9Var, float f, float f2, id9 id9Var, byte b) {
        this.a = b;
        this.b = hr1Var;
        this.c = i;
        this.d = z;
        this.e = vc9Var;
        this.f = f;
        this.h = f2;
        this.n = id9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                nm.i3(new gr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                yv1 yv1Var = this.b.s;
                hh0 U6 = yv1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) yv1Var).currentAccount;
                    ed9.d(yv1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    ed9.f();
                    return;
                }
                return;
        }
    }
}
