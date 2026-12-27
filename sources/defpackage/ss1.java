package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ss1 implements Runnable {
    public final byte a;
    public final ts1 b;
    public final int c;
    public final boolean d;
    public final vl9 e;
    public final float f;
    public final float h;
    public final jm9 n;

    public ss1(ts1 ts1Var, int i, boolean z, vl9 vl9Var, float f, float f2, jm9 jm9Var, byte b) {
        this.a = b;
        this.b = ts1Var;
        this.c = i;
        this.d = z;
        this.e = vl9Var;
        this.f = f;
        this.h = f2;
        this.n = jm9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                an.i3(new ss1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                rx1 rx1Var = this.b.s;
                ai0 U6 = rx1Var.U6(this.c, true);
                if (this.d) {
                    i = ((e) rx1Var).currentAccount;
                    fm9.d(rx1Var, this.e, U6, null, this.f, this.h, this.n, i, 1);
                    fm9.f();
                    return;
                }
                return;
        }
    }
}
