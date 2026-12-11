package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class mx9 implements Runnable {
    public final byte a;
    public final tx9 b;

    public mx9(tx9 tx9Var, byte b) {
        this.a = b;
        this.b = tx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tx9 tx9Var = this.b;
        switch (b) {
            case 0:
                gz9 gz9Var = tx9Var.V;
                if (gz9Var != null && tx9Var.X) {
                    tx9Var.X = false;
                    g11 g11Var = gz9Var.e;
                    Objects.requireNonNull(g11Var);
                    gz9Var.b.post(new p01(g11Var, (byte) 7));
                    return;
                } else if (!tx9Var.w && tx9Var.P != null && gz9Var == null) {
                    tx9Var.V = new gz9(tx9Var.e, tx9Var.f, tx9Var.k(), new sx9(tx9Var));
                    hz9 hz9Var = new hz9();
                    tx9Var.W = hz9Var;
                    qx9 qx9Var = tx9Var.Q;
                    if (qx9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = hz9Var.a;
                        if (!copyOnWriteArrayList.contains(qx9Var)) {
                            copyOnWriteArrayList.add(qx9Var);
                        }
                    }
                    tx9Var.V.l(tx9Var.W, null);
                    gz9 gz9Var2 = tx9Var.V;
                    float f = tx9Var.H;
                    gz9Var2.getClass();
                    gz9Var2.b.post(new fu(gz9Var2, f, (byte) 5));
                    tx9Var.V.k(a.o());
                    gz9 gz9Var3 = tx9Var.V;
                    gz9Var3.getClass();
                    gz9Var3.b.post(new xx9(gz9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                tx9Var.C(true);
                return;
            default:
                tx9Var.C(true);
                return;
        }
    }
}
