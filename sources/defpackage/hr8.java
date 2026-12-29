package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class hr8 extends dr8 {
    public final bw6 b;
    public final nha c;

    public hr8(nha nhaVar) {
        au5 au5Var;
        this.c = nhaVar;
        bw6 bw6Var = nhaVar.y;
        this.b = bw6Var;
        this.a.o0(nm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.m0(0, 0, true);
        String str = bw6Var.g;
        int i = bw6Var.C;
        if (str != null) {
            au5Var = au5.g(str);
        } else {
            String str2 = bw6Var.c;
            if (str2 != null) {
                au5Var = au5.g(str2);
            } else if (bw6Var.I != null) {
                if (bw6Var.b && !bw6Var.d()) {
                    StringBuilder m = mob.m(i, "vthumb://", ":");
                    m.append(bw6Var.I);
                    au5Var = au5.g(m.toString());
                } else {
                    StringBuilder m2 = mob.m(i, "thumb://", ":");
                    m2.append(bw6Var.I);
                    au5Var = au5.g(m2.toString());
                    imageReceiver.m0(bw6Var.J, bw6Var.K, true);
                }
            } else {
                imageReceiver.f();
                au5Var = null;
            }
        }
        au5 au5Var2 = au5Var;
        if (au5Var2 != null) {
            imageReceiver.b0(au5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
