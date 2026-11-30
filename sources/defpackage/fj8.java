package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class fj8 extends bj8 {
    public final rp6 b;
    public final daa c;

    public fj8(daa daaVar) {
        io5 io5Var;
        this.c = daaVar;
        rp6 rp6Var = daaVar.y;
        this.b = rp6Var;
        this.a.q0(gl.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = rp6Var.g;
        int i = rp6Var.C;
        String str2 = rp6Var.I;
        if (str != null) {
            io5Var = io5.g(str);
        } else {
            String str3 = rp6Var.c;
            if (str3 != null) {
                io5Var = io5.g(str3);
            } else if (str2 != null) {
                if (rp6Var.b && !rp6Var.d()) {
                    io5Var = io5.g("vthumb://" + i + ":" + str2);
                } else {
                    io5Var = io5.g("thumb://" + i + ":" + str2);
                    imageReceiver.o0(rp6Var.J, rp6Var.K, true);
                }
            } else {
                imageReceiver.f();
                io5Var = null;
            }
        }
        io5 io5Var2 = io5Var;
        if (io5Var2 != null) {
            imageReceiver.d0(io5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
