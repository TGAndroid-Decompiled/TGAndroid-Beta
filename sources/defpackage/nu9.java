package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class nu9 implements Runnable {
    public final byte a;
    public final tu9 b;

    public nu9(tu9 tu9Var, byte b) {
        this.a = b;
        this.b = tu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu9 tu9Var = this.b;
        switch (b) {
            case 0:
                iw9 iw9Var = tu9Var.V;
                if (iw9Var != null && tu9Var.X) {
                    tu9Var.X = false;
                    j01 j01Var = iw9Var.e;
                    Objects.requireNonNull(j01Var);
                    iw9Var.b.post(new sz0(j01Var, (byte) 7));
                    return;
                } else if (!tu9Var.w && tu9Var.P != null && iw9Var == null) {
                    tu9Var.V = new iw9(tu9Var.e, tu9Var.f, tu9Var.k(), new su9(tu9Var));
                    jw9 jw9Var = new jw9();
                    tu9Var.W = jw9Var;
                    qu9 qu9Var = tu9Var.Q;
                    if (qu9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = jw9Var.a;
                        if (!copyOnWriteArrayList.contains(qu9Var)) {
                            copyOnWriteArrayList.add(qu9Var);
                        }
                    }
                    tu9Var.V.l(tu9Var.W, null);
                    iw9 iw9Var2 = tu9Var.V;
                    float f = tu9Var.H;
                    iw9Var2.getClass();
                    iw9Var2.b.post(new gt(iw9Var2, f, (byte) 5));
                    tu9Var.V.k(a.o());
                    iw9 iw9Var3 = tu9Var.V;
                    iw9Var3.getClass();
                    iw9Var3.b.post(new xu9(iw9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                tu9Var.C(true);
                return;
            default:
                tu9Var.C(true);
                return;
        }
    }
}
