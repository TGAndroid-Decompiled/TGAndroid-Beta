package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class pl8 extends ll8 {
    public final rr6 b;
    public final jca c;

    public pl8(jca jcaVar) {
        iq5 iq5Var;
        this.c = jcaVar;
        rr6 rr6Var = jcaVar.y;
        this.b = rr6Var;
        this.a.q0(gl.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = rr6Var.g;
        int i = rr6Var.C;
        if (str != null) {
            iq5Var = iq5.g(str);
        } else {
            String str2 = rr6Var.c;
            if (str2 != null) {
                iq5Var = iq5.g(str2);
            } else if (rr6Var.I != null) {
                if (rr6Var.b && !rr6Var.d()) {
                    StringBuilder l = jm9.l(i, "vthumb://", ":");
                    l.append(rr6Var.I);
                    iq5Var = iq5.g(l.toString());
                } else {
                    StringBuilder l2 = jm9.l(i, "thumb://", ":");
                    l2.append(rr6Var.I);
                    iq5Var = iq5.g(l2.toString());
                    imageReceiver.o0(rr6Var.J, rr6Var.K, true);
                }
            } else {
                imageReceiver.f();
                iq5Var = null;
            }
        }
        iq5 iq5Var2 = iq5Var;
        if (iq5Var2 != null) {
            imageReceiver.d0(iq5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
