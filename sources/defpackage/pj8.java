package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class pj8 extends lj8 {
    public final lq6 b;
    public final iaa c;

    public pj8(iaa iaaVar) {
        ep5 ep5Var;
        this.c = iaaVar;
        lq6 lq6Var = iaaVar.y;
        this.b = lq6Var;
        this.a.q0(hm.L(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = lq6Var.g;
        int i = lq6Var.C;
        if (str != null) {
            ep5Var = ep5.g(str);
        } else {
            String str2 = lq6Var.c;
            if (str2 != null) {
                ep5Var = ep5.g(str2);
            } else if (lq6Var.I != null) {
                if (lq6Var.b && !lq6Var.d()) {
                    StringBuilder m = mk9.m(i, "vthumb://", ":");
                    m.append(lq6Var.I);
                    ep5Var = ep5.g(m.toString());
                } else {
                    StringBuilder m2 = mk9.m(i, "thumb://", ":");
                    m2.append(lq6Var.I);
                    ep5Var = ep5.g(m2.toString());
                    imageReceiver.o0(lq6Var.J, lq6Var.K, true);
                }
            } else {
                imageReceiver.f();
                ep5Var = null;
            }
        }
        ep5 ep5Var2 = ep5Var;
        if (ep5Var2 != null) {
            imageReceiver.d0(ep5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
