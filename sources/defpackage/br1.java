package defpackage;

import org.telegram.ui.ActionBar.e;
public final class br1 implements kp7 {
    public final int a;
    public final er6 b;
    public final zv1 c;
    public final zv1 d;

    public br1(zv1 zv1Var, int i, er6 er6Var, zv1 zv1Var2) {
        this.d = zv1Var;
        this.a = i;
        this.b = er6Var;
        this.c = zv1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = op7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            hm.d3(new ar1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            op7.f(i3).n(this, i4);
        }
    }
}
