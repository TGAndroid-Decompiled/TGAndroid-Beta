package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class hs9 implements Runnable {
    public final byte a;
    public final ns9 b;

    public hs9(ns9 ns9Var, byte b) {
        this.a = b;
        this.b = ns9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns9 ns9Var = this.b;
        switch (b) {
            case 0:
                au9 au9Var = ns9Var.V;
                if (au9Var != null && ns9Var.X) {
                    ns9Var.X = false;
                    yz0 yz0Var = au9Var.e;
                    Objects.requireNonNull(yz0Var);
                    au9Var.b.post(new hz0(yz0Var, (byte) 7));
                    return;
                } else if (!ns9Var.w && ns9Var.P != null && au9Var == null) {
                    ns9Var.V = new au9(ns9Var.e, ns9Var.f, ns9Var.k(), new ms9(ns9Var));
                    bu9 bu9Var = new bu9();
                    ns9Var.W = bu9Var;
                    ks9 ks9Var = ns9Var.Q;
                    if (ks9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = bu9Var.a;
                        if (!copyOnWriteArrayList.contains(ks9Var)) {
                            copyOnWriteArrayList.add(ks9Var);
                        }
                    }
                    ns9Var.V.l(ns9Var.W, null);
                    au9 au9Var2 = ns9Var.V;
                    float f = ns9Var.H;
                    au9Var2.getClass();
                    au9Var2.b.post(new ht(au9Var2, f, (byte) 5));
                    ns9Var.V.k(a.o());
                    au9 au9Var3 = ns9Var.V;
                    au9Var3.getClass();
                    au9Var3.b.post(new rs9(au9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                ns9Var.C(true);
                return;
            default:
                ns9Var.C(true);
                return;
        }
    }
}
