package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class ru9 implements Runnable {
    public final byte a;
    public final xu9 b;

    public ru9(xu9 xu9Var, byte b) {
        this.a = b;
        this.b = xu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xu9 xu9Var = this.b;
        switch (b) {
            case 0:
                mw9 mw9Var = xu9Var.V;
                if (mw9Var != null && xu9Var.X) {
                    xu9Var.X = false;
                    j01 j01Var = mw9Var.e;
                    Objects.requireNonNull(j01Var);
                    mw9Var.b.post(new sz0(j01Var, (byte) 7));
                    return;
                } else if (!xu9Var.w && xu9Var.P != null && mw9Var == null) {
                    xu9Var.V = new mw9(xu9Var.e, xu9Var.f, xu9Var.k(), new wu9(xu9Var));
                    nw9 nw9Var = new nw9();
                    xu9Var.W = nw9Var;
                    uu9 uu9Var = xu9Var.Q;
                    if (uu9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = nw9Var.a;
                        if (!copyOnWriteArrayList.contains(uu9Var)) {
                            copyOnWriteArrayList.add(uu9Var);
                        }
                    }
                    xu9Var.V.l(xu9Var.W, null);
                    mw9 mw9Var2 = xu9Var.V;
                    float f = xu9Var.H;
                    mw9Var2.getClass();
                    mw9Var2.b.post(new gt(mw9Var2, f, (byte) 5));
                    xu9Var.V.k(a.o());
                    mw9 mw9Var3 = xu9Var.V;
                    mw9Var3.getClass();
                    mw9Var3.b.post(new bv9(mw9Var3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                xu9Var.C(true);
                return;
            default:
                xu9Var.C(true);
                return;
        }
    }
}
