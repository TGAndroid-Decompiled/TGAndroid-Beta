package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ep8 extends ap8 {
    public final hu6 b;
    public final pfa c;

    public ep8(pfa pfaVar) {
        ws5 ws5Var;
        this.c = pfaVar;
        hu6 hu6Var = pfaVar.y;
        this.b = hu6Var;
        this.a.q0(bm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = hu6Var.g;
        int i = hu6Var.C;
        if (str != null) {
            ws5Var = ws5.g(str);
        } else {
            String str2 = hu6Var.c;
            if (str2 != null) {
                ws5Var = ws5.g(str2);
            } else if (hu6Var.I != null) {
                if (hu6Var.b && !hu6Var.d()) {
                    StringBuilder m = op9.m(i, "vthumb://", ":");
                    m.append(hu6Var.I);
                    ws5Var = ws5.g(m.toString());
                } else {
                    StringBuilder m2 = op9.m(i, "thumb://", ":");
                    m2.append(hu6Var.I);
                    ws5Var = ws5.g(m2.toString());
                    imageReceiver.o0(hu6Var.J, hu6Var.K, true);
                }
            } else {
                imageReceiver.f();
                ws5Var = null;
            }
        }
        ws5 ws5Var2 = ws5Var;
        if (ws5Var2 != null) {
            imageReceiver.d0(ws5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
