package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class jm8 extends fm8 {
    public final ls6 b;
    public final cda c;

    public jm8(cda cdaVar) {
        dr5 dr5Var;
        this.c = cdaVar;
        ls6 ls6Var = cdaVar.y;
        this.b = ls6Var;
        this.a.q0(ol.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = ls6Var.g;
        int i = ls6Var.C;
        if (str != null) {
            dr5Var = dr5.g(str);
        } else {
            String str2 = ls6Var.c;
            if (str2 != null) {
                dr5Var = dr5.g(str2);
            } else if (ls6Var.I != null) {
                if (ls6Var.b && !ls6Var.d()) {
                    StringBuilder m = dn9.m(i, "vthumb://", ":");
                    m.append(ls6Var.I);
                    dr5Var = dr5.g(m.toString());
                } else {
                    StringBuilder m2 = dn9.m(i, "thumb://", ":");
                    m2.append(ls6Var.I);
                    dr5Var = dr5.g(m2.toString());
                    imageReceiver.o0(ls6Var.J, ls6Var.K, true);
                }
            } else {
                imageReceiver.f();
                dr5Var = null;
            }
        }
        dr5 dr5Var2 = dr5Var;
        if (dr5Var2 != null) {
            imageReceiver.d0(dr5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
