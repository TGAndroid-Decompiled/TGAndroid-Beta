package defpackage;

import org.telegram.ui.ActionBar.e;
public final class cr1 implements zr7 {
    public final int a;
    public final dt6 b;
    public final bw1 c;
    public final bw1 d;

    public cr1(bw1 bw1Var, int i, dt6 dt6Var, bw1 bw1Var2) {
        this.d = bw1Var;
        this.a = i;
        this.b = dt6Var;
        this.c = bw1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = ds7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            ol.e3(new br1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            ds7.f(i3).n(this, i4);
        }
    }
}
