package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class nm8 extends jm8 {
    public final ds6 b;
    public final gba c;

    public nm8(gba gbaVar) {
        tq5 tq5Var;
        this.c = gbaVar;
        ds6 ds6Var = gbaVar.y;
        this.b = ds6Var;
        this.a.o0(pm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.m0(0, 0, true);
        String str = ds6Var.g;
        int i = ds6Var.C;
        if (str != null) {
            tq5Var = tq5.g(str);
        } else {
            String str2 = ds6Var.c;
            if (str2 != null) {
                tq5Var = tq5.g(str2);
            } else if (ds6Var.I != null) {
                if (ds6Var.b && !ds6Var.d()) {
                    StringBuilder n = loa.n(i, "vthumb://", ":");
                    n.append(ds6Var.I);
                    tq5Var = tq5.g(n.toString());
                } else {
                    StringBuilder n2 = loa.n(i, "thumb://", ":");
                    n2.append(ds6Var.I);
                    tq5Var = tq5.g(n2.toString());
                    imageReceiver.m0(ds6Var.J, ds6Var.K, true);
                }
            } else {
                imageReceiver.f();
                tq5Var = null;
            }
        }
        tq5 tq5Var2 = tq5Var;
        if (tq5Var2 != null) {
            imageReceiver.b0(tq5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
