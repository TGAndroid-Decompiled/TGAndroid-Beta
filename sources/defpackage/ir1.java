package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ir1 implements ut7 {
    public final int a;
    public final vt6 b;
    public final gw1 c;
    public final gw1 d;

    public ir1(gw1 gw1Var, int i, vt6 vt6Var, gw1 gw1Var2) {
        this.d = gw1Var;
        this.a = i;
        this.b = vt6Var;
        this.c = gw1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = yt7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            ul.f3(new hr1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            yt7.f(i3).n(this, i4);
        }
    }
}
