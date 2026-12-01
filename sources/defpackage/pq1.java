package defpackage;

import org.telegram.ui.ActionBar.e;
public final class pq1 implements jr7 {
    public final int a;
    public final ls6 b;
    public final ov1 c;
    public final ov1 d;

    public pq1(ov1 ov1Var, int i, ls6 ls6Var, ov1 ov1Var2) {
        this.d = ov1Var;
        this.a = i;
        this.b = ls6Var;
        this.c = ov1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = nr7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            gl.e3(new oq1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            nr7.f(i3).n(this, i4);
        }
    }
}
