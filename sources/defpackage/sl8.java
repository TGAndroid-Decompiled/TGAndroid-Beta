package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class sl8 extends ol8 {
    public final sr6 b;
    public final mca c;

    public sl8(mca mcaVar) {
        jq5 jq5Var;
        this.c = mcaVar;
        sr6 sr6Var = mcaVar.y;
        this.b = sr6Var;
        this.a.q0(gl.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = sr6Var.g;
        int i = sr6Var.C;
        if (str != null) {
            jq5Var = jq5.g(str);
        } else {
            String str2 = sr6Var.c;
            if (str2 != null) {
                jq5Var = jq5.g(str2);
            } else if (sr6Var.I != null) {
                if (sr6Var.b && !sr6Var.d()) {
                    StringBuilder l = mm9.l(i, "vthumb://", ":");
                    l.append(sr6Var.I);
                    jq5Var = jq5.g(l.toString());
                } else {
                    StringBuilder l2 = mm9.l(i, "thumb://", ":");
                    l2.append(sr6Var.I);
                    jq5Var = jq5.g(l2.toString());
                    imageReceiver.o0(sr6Var.J, sr6Var.K, true);
                }
            } else {
                imageReceiver.f();
                jq5Var = null;
            }
        }
        jq5 jq5Var2 = jq5Var;
        if (jq5Var2 != null) {
            imageReceiver.d0(jq5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
