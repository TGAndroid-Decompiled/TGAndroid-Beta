package defpackage;

import org.telegram.ui.ActionBar.e;
public final class lr1 implements nu7 {
    public final int a;
    public final ou6 b;
    public final hw1 c;
    public final hw1 d;

    public lr1(hw1 hw1Var, int i, ou6 ou6Var, hw1 hw1Var2) {
        this.d = hw1Var;
        this.a = i;
        this.b = ou6Var;
        this.c = hw1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = ru7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            am.g3(new kr1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            ru7.f(i3).n(this, i4);
        }
    }
}
