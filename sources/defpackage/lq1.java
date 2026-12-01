package defpackage;

import org.telegram.ui.ActionBar.e;
public final class lq1 implements Runnable {
    public final byte a;
    public final mq1 b;
    public final int c;
    public final boolean d;
    public final y89 e;
    public final float f;
    public final float h;
    public final m99 n;

    public lq1(mq1 mq1Var, int i, boolean z, y89 y89Var, float f, float f2, m99 m99Var, byte b) {
        this.a = b;
        this.b = mq1Var;
        this.c = i;
        this.d = z;
        this.e = y89Var;
        this.f = f;
        this.h = f2;
        this.n = m99Var;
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
                tf0 K6 = ov1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) ov1Var).currentAccount;
                    i99.d(ov1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    i99.f();
                    return;
                }
                return;
        }
    }
}
