package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class pp8 extends lp8 {
    public final uu6 b;
    public final ufa c;

    public pp8(ufa ufaVar) {
        yt5 yt5Var;
        this.c = ufaVar;
        uu6 uu6Var = ufaVar.y;
        this.b = uu6Var;
        this.a.o0(nm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.m0(0, 0, true);
        String str = uu6Var.g;
        int i = uu6Var.C;
        if (str != null) {
            yt5Var = yt5.g(str);
        } else {
            String str2 = uu6Var.c;
            if (str2 != null) {
                yt5Var = yt5.g(str2);
            } else if (uu6Var.I != null) {
                if (uu6Var.b && !uu6Var.d()) {
                    StringBuilder m = emb.m(i, "vthumb://", ":");
                    m.append(uu6Var.I);
                    yt5Var = yt5.g(m.toString());
                } else {
                    StringBuilder m2 = emb.m(i, "thumb://", ":");
                    m2.append(uu6Var.I);
                    yt5Var = yt5.g(m2.toString());
                    imageReceiver.m0(uu6Var.J, uu6Var.K, true);
                }
            } else {
                imageReceiver.f();
                yt5Var = null;
            }
        }
        yt5 yt5Var2 = yt5Var;
        if (yt5Var2 != null) {
            imageReceiver.b0(yt5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
