package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class aq8 extends wp8 {
    public final wu6 b;
    public final sga c;

    public aq8(sga sgaVar) {
        vt5 vt5Var;
        this.c = sgaVar;
        wu6 wu6Var = sgaVar.y;
        this.b = wu6Var;
        this.a.q0(bm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = wu6Var.g;
        int i = wu6Var.C;
        if (str != null) {
            vt5Var = vt5.g(str);
        } else {
            String str2 = wu6Var.c;
            if (str2 != null) {
                vt5Var = vt5.g(str2);
            } else if (wu6Var.I != null) {
                if (wu6Var.b && !wu6Var.d()) {
                    StringBuilder l = ss9.l(i, "vthumb://", ":");
                    l.append(wu6Var.I);
                    vt5Var = vt5.g(l.toString());
                } else {
                    StringBuilder l2 = ss9.l(i, "thumb://", ":");
                    l2.append(wu6Var.I);
                    vt5Var = vt5.g(l2.toString());
                    imageReceiver.o0(wu6Var.J, wu6Var.K, true);
                }
            } else {
                imageReceiver.f();
                vt5Var = null;
            }
        }
        vt5 vt5Var2 = vt5Var;
        if (vt5Var2 != null) {
            imageReceiver.d0(vt5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
