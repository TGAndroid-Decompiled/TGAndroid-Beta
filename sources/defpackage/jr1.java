package defpackage;

import org.telegram.ui.ActionBar.e;
public final class jr1 implements Runnable {
    public final byte a;
    public final kr1 b;
    public final int c;
    public final boolean d;
    public final nc9 e;
    public final float f;
    public final float h;
    public final bd9 n;

    public jr1(kr1 kr1Var, int i, boolean z, nc9 nc9Var, float f, float f2, bd9 bd9Var, byte b) {
        this.a = b;
        this.b = kr1Var;
        this.c = i;
        this.d = z;
        this.e = nc9Var;
        this.f = f;
        this.h = f2;
        this.n = bd9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                bm.g3(new jr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                kw1 kw1Var = this.b.s;
                rg0 L6 = kw1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) kw1Var).currentAccount;
                    xc9.d(kw1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    xc9.f();
                    return;
                }
                return;
        }
    }
}
