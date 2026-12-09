package defpackage;

import org.telegram.ui.ActionBar.e;
public final class nr1 implements zu7 {
    public final int a;
    public final av6 b;
    public final kw1 c;
    public final kw1 d;

    public nr1(kw1 kw1Var, int i, av6 av6Var, kw1 kw1Var2) {
        this.d = kw1Var;
        this.a = i;
        this.b = av6Var;
        this.c = kw1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = dv7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            bm.g3(new mr1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            dv7.f(i3).n(this, i4);
        }
    }
}
