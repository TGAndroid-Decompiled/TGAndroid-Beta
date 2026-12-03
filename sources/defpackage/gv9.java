package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class gv9 implements Runnable {
    public final byte a;
    public final mv9 b;

    public gv9(mv9 mv9Var, byte b) {
        this.a = b;
        this.b = mv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mv9 mv9Var = this.b;
        switch (b) {
            case 0:
                ax9 ax9Var = mv9Var.V;
                if (ax9Var != null && mv9Var.X) {
                    mv9Var.X = false;
                    v01 v01Var = ax9Var.e;
                    Objects.requireNonNull(v01Var);
                    ax9Var.b.post(new e01(v01Var, (byte) 7));
                    return;
                } else if (!mv9Var.w && mv9Var.P != null && ax9Var == null) {
                    mv9Var.V = new ax9(mv9Var.e, mv9Var.f, mv9Var.k(), new lv9(mv9Var));
                    bx9 bx9Var = new bx9();
                    mv9Var.W = bx9Var;
                    jv9 jv9Var = mv9Var.Q;
                    if (jv9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = bx9Var.a;
                        if (!copyOnWriteArrayList.contains(jv9Var)) {
                            copyOnWriteArrayList.add(jv9Var);
                        }
                    }
                    mv9Var.V.l(mv9Var.W, null);
                    ax9 ax9Var2 = mv9Var.V;
                    float f = mv9Var.H;
                    ax9Var2.getClass();
                    ax9Var2.b.post(new ut(ax9Var2, f, (byte) 5));
                    mv9Var.V.k(a.o());
                    ax9 ax9Var3 = mv9Var.V;
                    ax9Var3.getClass();
                    ax9Var3.b.post(new qv9(ax9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                mv9Var.C(true);
                return;
            default:
                mv9Var.C(true);
                return;
        }
    }
}
