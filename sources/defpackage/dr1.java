package defpackage;

import org.telegram.ui.ActionBar.e;
public final class dr1 implements tw7 {
    public final int a;
    public final rw6 b;
    public final zv1 c;
    public final zv1 d;

    public dr1(zv1 zv1Var, int i, rw6 rw6Var, zv1 zv1Var2) {
        this.d = zv1Var;
        this.a = i;
        this.b = rw6Var;
        this.c = zv1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = xw7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            bm.h3(new cr1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            xw7.f(i3).n(this, i4);
        }
    }
}
