package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class ow9 implements Runnable {
    public final byte a;
    public final uw9 b;

    public ow9(uw9 uw9Var, byte b) {
        this.a = b;
        this.b = uw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uw9 uw9Var = this.b;
        switch (b) {
            case 0:
                jy9 jy9Var = uw9Var.V;
                if (jy9Var != null && uw9Var.X) {
                    uw9Var.X = false;
                    w01 w01Var = jy9Var.e;
                    Objects.requireNonNull(w01Var);
                    jy9Var.b.post(new f01(w01Var, (byte) 7));
                    return;
                } else if (!uw9Var.w && uw9Var.P != null && jy9Var == null) {
                    uw9Var.V = new jy9(uw9Var.e, uw9Var.f, uw9Var.k(), new tw9(uw9Var));
                    ky9 ky9Var = new ky9();
                    uw9Var.W = ky9Var;
                    rw9 rw9Var = uw9Var.Q;
                    if (rw9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = ky9Var.a;
                        if (!copyOnWriteArrayList.contains(rw9Var)) {
                            copyOnWriteArrayList.add(rw9Var);
                        }
                    }
                    uw9Var.V.l(uw9Var.W, null);
                    jy9 jy9Var2 = uw9Var.V;
                    float f = uw9Var.H;
                    jy9Var2.getClass();
                    jy9Var2.b.post(new vt(jy9Var2, f, (byte) 5));
                    uw9Var.V.k(a.o());
                    jy9 jy9Var3 = uw9Var.V;
                    jy9Var3.getClass();
                    jy9Var3.b.post(new yw9(jy9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                uw9Var.C(true);
                return;
            default:
                uw9Var.C(true);
                return;
        }
    }
}
