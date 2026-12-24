package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class qr8 extends mr8 {
    public final xv6 b;
    public final oia c;

    public qr8(oia oiaVar) {
        gu5 gu5Var;
        this.c = oiaVar;
        xv6 xv6Var = oiaVar.y;
        this.b = xv6Var;
        this.a.o0(bm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.m0(0, 0, true);
        String str = xv6Var.g;
        int i = xv6Var.C;
        if (str != null) {
            gu5Var = gu5.g(str);
        } else {
            String str2 = xv6Var.c;
            if (str2 != null) {
                gu5Var = gu5.g(str2);
            } else if (xv6Var.I != null) {
                if (xv6Var.b && !xv6Var.d()) {
                    StringBuilder m = nu9.m(i, "vthumb://", ":");
                    m.append(xv6Var.I);
                    gu5Var = gu5.g(m.toString());
                } else {
                    StringBuilder m2 = nu9.m(i, "thumb://", ":");
                    m2.append(xv6Var.I);
                    gu5Var = gu5.g(m2.toString());
                    imageReceiver.m0(xv6Var.J, xv6Var.K, true);
                }
            } else {
                imageReceiver.f();
                gu5Var = null;
            }
        }
        gu5 gu5Var2 = gu5Var;
        if (gu5Var2 != null) {
            imageReceiver.b0(gu5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
