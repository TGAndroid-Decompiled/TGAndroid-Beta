package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ds1 implements r18 {
    public final int a;
    public final i17 b;
    public final zw1 c;
    public final zw1 d;

    public ds1(zw1 zw1Var, int i, i17 i17Var, zw1 zw1Var2) {
        this.d = zw1Var;
        this.a = i;
        this.b = i17Var;
        this.c = zw1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = v18.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            cm.g3(new cs1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            v18.f(i3).n(this, i4);
        }
    }
}
