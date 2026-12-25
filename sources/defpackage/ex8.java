package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ex8 extends ax8 {
    public final l17 b;
    public final dpa c;

    public ex8(dpa dpaVar) {
        tz5 tz5Var;
        this.c = dpaVar;
        l17 l17Var = dpaVar.y;
        this.b = l17Var;
        this.a.p0(cn.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.n0(0, 0, true);
        String str = l17Var.g;
        int i = l17Var.C;
        if (str != null) {
            tz5Var = tz5.g(str);
        } else {
            String str2 = l17Var.c;
            if (str2 != null) {
                tz5Var = tz5.g(str2);
            } else if (l17Var.I != null) {
                if (l17Var.b && !l17Var.d()) {
                    StringBuilder l = bxb.l(i, "vthumb://", ":");
                    l.append(l17Var.I);
                    tz5Var = tz5.g(l.toString());
                } else {
                    StringBuilder l2 = bxb.l(i, "thumb://", ":");
                    l2.append(l17Var.I);
                    tz5Var = tz5.g(l2.toString());
                    imageReceiver.n0(l17Var.J, l17Var.K, true);
                }
            } else {
                imageReceiver.f();
                tz5Var = null;
            }
        }
        tz5 tz5Var2 = tz5Var;
        if (tz5Var2 != null) {
            imageReceiver.c0(tz5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
