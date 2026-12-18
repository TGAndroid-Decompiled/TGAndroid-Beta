package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class rw8 extends nw8 {
    public final p07 b;
    public final moa c;

    public rw8(moa moaVar) {
        qy5 qy5Var;
        this.c = moaVar;
        p07 p07Var = moaVar.y;
        this.b = p07Var;
        this.a.p0(cm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.n0(0, 0, true);
        String str = p07Var.g;
        int i = p07Var.C;
        if (str != null) {
            qy5Var = qy5.g(str);
        } else {
            String str2 = p07Var.c;
            if (str2 != null) {
                qy5Var = qy5.g(str2);
            } else if (p07Var.I != null) {
                if (p07Var.b && !p07Var.d()) {
                    StringBuilder m = le9.m(i, "vthumb://", ":");
                    m.append(p07Var.I);
                    qy5Var = qy5.g(m.toString());
                } else {
                    StringBuilder m2 = le9.m(i, "thumb://", ":");
                    m2.append(p07Var.I);
                    qy5Var = qy5.g(m2.toString());
                    imageReceiver.n0(p07Var.J, p07Var.K, true);
                }
            } else {
                imageReceiver.f();
                qy5Var = null;
            }
        }
        qy5 qy5Var2 = qy5Var;
        if (qy5Var2 != null) {
            imageReceiver.c0(qy5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
