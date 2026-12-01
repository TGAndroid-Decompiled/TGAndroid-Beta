package defpackage;

import org.telegram.ui.ActionBar.e;
public final class lq1 implements Runnable {
    public final byte a;
    public final mq1 b;
    public final int c;
    public final boolean d;
    public final a99 e;
    public final float f;
    public final float h;
    public final o99 n;

    public lq1(mq1 mq1Var, int i, boolean z, a99 a99Var, float f, float f2, o99 o99Var, byte b) {
        this.a = b;
        this.b = mq1Var;
        this.c = i;
        this.d = z;
        this.e = a99Var;
        this.f = f;
        this.h = f2;
        this.n = o99Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                gl.e3(new lq1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                ov1 ov1Var = this.b.s;
                tf0 L6 = ov1Var.L6(this.c, true);
                if (this.d) {
                    i = ((e) ov1Var).currentAccount;
                    k99.d(ov1Var, this.e, L6, null, this.f, this.h, this.n, i, 1);
                    k99.f();
                    return;
                }
                return;
        }
    }
}
