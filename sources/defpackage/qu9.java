package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class qu9 implements Runnable {
    public final byte a;
    public final wu9 b;

    public qu9(wu9 wu9Var, byte b) {
        this.a = b;
        this.b = wu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wu9 wu9Var = this.b;
        switch (b) {
            case 0:
                lw9 lw9Var = wu9Var.V;
                if (lw9Var != null && wu9Var.X) {
                    wu9Var.X = false;
                    j01 j01Var = lw9Var.e;
                    Objects.requireNonNull(j01Var);
                    lw9Var.b.post(new sz0(j01Var, (byte) 7));
                    return;
                } else if (!wu9Var.w && wu9Var.P != null && lw9Var == null) {
                    wu9Var.V = new lw9(wu9Var.e, wu9Var.f, wu9Var.k(), new vu9(wu9Var));
                    mw9 mw9Var = new mw9();
                    wu9Var.W = mw9Var;
                    tu9 tu9Var = wu9Var.Q;
                    if (tu9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = mw9Var.a;
                        if (!copyOnWriteArrayList.contains(tu9Var)) {
                            copyOnWriteArrayList.add(tu9Var);
                        }
                    }
                    wu9Var.V.l(wu9Var.W, null);
                    lw9 lw9Var2 = wu9Var.V;
                    float f = wu9Var.H;
                    lw9Var2.getClass();
                    lw9Var2.b.post(new gt(lw9Var2, f, (byte) 5));
                    wu9Var.V.k(a.o());
                    lw9 lw9Var3 = wu9Var.V;
                    lw9Var3.getClass();
                    lw9Var3.b.post(new av9(lw9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                wu9Var.C(true);
                return;
            default:
                wu9Var.C(true);
                return;
        }
    }
}
