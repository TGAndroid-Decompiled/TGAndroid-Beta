package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class qn8 extends mn8 {
    public final ws6 b;
    public final jea c;

    public qn8(jea jeaVar) {
        lr5 lr5Var;
        this.c = jeaVar;
        ws6 ws6Var = jeaVar.y;
        this.b = ws6Var;
        this.a.q0(pl.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = ws6Var.g;
        int i = ws6Var.C;
        if (str != null) {
            lr5Var = lr5.g(str);
        } else {
            String str2 = ws6Var.c;
            if (str2 != null) {
                lr5Var = lr5.g(str2);
            } else if (ws6Var.I != null) {
                if (ws6Var.b && !ws6Var.d()) {
                    StringBuilder l = io9.l(i, "vthumb://", ":");
                    l.append(ws6Var.I);
                    lr5Var = lr5.g(l.toString());
                } else {
                    StringBuilder l2 = io9.l(i, "thumb://", ":");
                    l2.append(ws6Var.I);
                    lr5Var = lr5.g(l2.toString());
                    imageReceiver.o0(ws6Var.J, ws6Var.K, true);
                }
            } else {
                imageReceiver.f();
                lr5Var = null;
            }
        }
        lr5 lr5Var2 = lr5Var;
        if (lr5Var2 != null) {
            imageReceiver.d0(lr5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
