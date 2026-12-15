package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class sy9 implements Runnable {
    public final byte a;
    public final yy9 b;

    public sy9(yy9 yy9Var, byte b) {
        this.a = b;
        this.b = yy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yy9 yy9Var = this.b;
        switch (b) {
            case 0:
                l0a l0aVar = yy9Var.V;
                if (l0aVar != null && yy9Var.X) {
                    yy9Var.X = false;
                    g11 g11Var = l0aVar.e;
                    Objects.requireNonNull(g11Var);
                    l0aVar.b.post(new p01(g11Var, (byte) 7));
                    return;
                } else if (!yy9Var.w && yy9Var.P != null && l0aVar == null) {
                    yy9Var.V = new l0a(yy9Var.e, yy9Var.f, yy9Var.k(), new xy9(yy9Var));
                    m0a m0aVar = new m0a();
                    yy9Var.W = m0aVar;
                    vy9 vy9Var = yy9Var.Q;
                    if (vy9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = m0aVar.a;
                        if (!copyOnWriteArrayList.contains(vy9Var)) {
                            copyOnWriteArrayList.add(vy9Var);
                        }
                    }
                    yy9Var.V.l(yy9Var.W, null);
                    l0a l0aVar2 = yy9Var.V;
                    float f = yy9Var.H;
                    l0aVar2.getClass();
                    l0aVar2.b.post(new gu(l0aVar2, f, (byte) 5));
                    yy9Var.V.k(a.o());
                    l0a l0aVar3 = yy9Var.V;
                    l0aVar3.getClass();
                    l0aVar3.b.post(new cz9(l0aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                yy9Var.C(true);
                return;
            default:
                yy9Var.C(true);
                return;
        }
    }
}
