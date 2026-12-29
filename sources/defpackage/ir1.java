package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ir1 implements Runnable {
    public final byte a;
    public final jr1 b;
    public final int c;
    public final boolean d;
    public final ne9 e;
    public final float f;
    public final float h;
    public final af9 n;

    public ir1(jr1 jr1Var, int i, boolean z, ne9 ne9Var, float f, float f2, af9 af9Var, byte b) {
        this.a = b;
        this.b = jr1Var;
        this.c = i;
        this.d = z;
        this.e = ne9Var;
        this.f = f;
        this.h = f2;
        this.n = af9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                nm.i3(new ir1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                yv1 yv1Var = this.b.s;
                hh0 U6 = yv1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) yv1Var).currentAccount;
                    we9.d(yv1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    we9.f();
                    return;
                }
                return;
        }
    }
}
