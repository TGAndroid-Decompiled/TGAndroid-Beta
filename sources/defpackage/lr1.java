package defpackage;

import org.telegram.ui.ActionBar.e;
public final class lr1 implements ax7 {
    public final int a;
    public final ww6 b;
    public final yv1 c;
    public final yv1 d;

    public lr1(yv1 yv1Var, int i, ww6 ww6Var, yv1 yv1Var2) {
        this.d = yv1Var;
        this.a = i;
        this.b = ww6Var;
        this.c = yv1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = ex7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            nm.i3(new kr1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            ex7.f(i3).n(this, i4);
        }
    }
}
