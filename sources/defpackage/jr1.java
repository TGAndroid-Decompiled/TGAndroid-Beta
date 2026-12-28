package defpackage;

import org.telegram.ui.ActionBar.e;
public final class jr1 implements uv7 {
    public final int a;
    public final qv6 b;
    public final yv1 c;
    public final yv1 d;

    public jr1(yv1 yv1Var, int i, qv6 qv6Var, yv1 yv1Var2) {
        this.d = yv1Var;
        this.a = i;
        this.b = qv6Var;
        this.c = yv1Var2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = yv7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            nm.i3(new ir1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            yv7.f(i3).n(this, i4);
        }
    }
}
