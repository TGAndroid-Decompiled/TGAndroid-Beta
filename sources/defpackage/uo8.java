package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class uo8 extends qo8 {
    public final vt6 b;
    public final hfa c;

    public uo8(hfa hfaVar) {
        vs5 vs5Var;
        this.c = hfaVar;
        vt6 vt6Var = hfaVar.y;
        this.b = vt6Var;
        this.a.q0(am.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = vt6Var.g;
        int i = vt6Var.C;
        if (str != null) {
            vs5Var = vs5.g(str);
        } else {
            String str2 = vt6Var.c;
            if (str2 != null) {
                vs5Var = vs5.g(str2);
            } else if (vt6Var.I != null) {
                if (vt6Var.b && !vt6Var.d()) {
                    StringBuilder m = gp9.m(i, "vthumb://", ":");
                    m.append(vt6Var.I);
                    vs5Var = vs5.g(m.toString());
                } else {
                    StringBuilder m2 = gp9.m(i, "thumb://", ":");
                    m2.append(vt6Var.I);
                    vs5Var = vs5.g(m2.toString());
                    imageReceiver.o0(vt6Var.J, vt6Var.K, true);
                }
            } else {
                imageReceiver.f();
                vs5Var = null;
            }
        }
        vs5 vs5Var2 = vs5Var;
        if (vs5Var2 != null) {
            imageReceiver.d0(vs5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
