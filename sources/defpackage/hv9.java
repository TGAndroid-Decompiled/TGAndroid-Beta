package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class hv9 implements Runnable {
    public final byte a;
    public final nv9 b;

    public hv9(nv9 nv9Var, byte b) {
        this.a = b;
        this.b = nv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nv9 nv9Var = this.b;
        switch (b) {
            case 0:
                bx9 bx9Var = nv9Var.V;
                if (bx9Var != null && nv9Var.X) {
                    nv9Var.X = false;
                    w01 w01Var = bx9Var.e;
                    Objects.requireNonNull(w01Var);
                    bx9Var.b.post(new f01(w01Var, (byte) 7));
                    return;
                } else if (!nv9Var.w && nv9Var.P != null && bx9Var == null) {
                    nv9Var.V = new bx9(nv9Var.e, nv9Var.f, nv9Var.k(), new mv9(nv9Var));
                    cx9 cx9Var = new cx9();
                    nv9Var.W = cx9Var;
                    kv9 kv9Var = nv9Var.Q;
                    if (kv9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = cx9Var.a;
                        if (!copyOnWriteArrayList.contains(kv9Var)) {
                            copyOnWriteArrayList.add(kv9Var);
                        }
                    }
                    nv9Var.V.l(nv9Var.W, null);
                    bx9 bx9Var2 = nv9Var.V;
                    float f = nv9Var.H;
                    bx9Var2.getClass();
                    bx9Var2.b.post(new vt(bx9Var2, f, (byte) 5));
                    nv9Var.V.k(a.o());
                    bx9 bx9Var3 = nv9Var.V;
                    bx9Var3.getClass();
                    bx9Var3.b.post(new rv9(bx9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                nv9Var.C(true);
                return;
            default:
                nv9Var.C(true);
                return;
        }
    }
}
