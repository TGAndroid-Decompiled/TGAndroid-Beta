package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class c0a implements Runnable {
    public final byte a;
    public final g0a b;

    public c0a(g0a g0aVar, byte b) {
        this.a = b;
        this.b = g0aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g0a g0aVar = this.b;
        switch (b) {
            case 0:
                p1a p1aVar = g0aVar.Y;
                if (p1aVar != null && g0aVar.a0) {
                    g0aVar.a0 = false;
                    p11 p11Var = p1aVar.e;
                    Objects.requireNonNull(p11Var);
                    p1aVar.b.post(new y01(p11Var, (byte) 7));
                    return;
                } else if (!g0aVar.w && g0aVar.S != null && p1aVar == null) {
                    g0aVar.Y = new p1a(g0aVar.e, g0aVar.f, g0aVar.k(), new xa8(g0aVar, (byte) 18));
                    q1a q1aVar = new q1a();
                    g0aVar.Z = q1aVar;
                    e0a e0aVar = g0aVar.T;
                    if (e0aVar != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = q1aVar.a;
                        if (!copyOnWriteArrayList.contains(e0aVar)) {
                            copyOnWriteArrayList.add(e0aVar);
                        }
                    }
                    g0aVar.Y.l(g0aVar.Z, null);
                    p1a p1aVar2 = g0aVar.Y;
                    float f = g0aVar.K;
                    p1aVar2.getClass();
                    p1aVar2.b.post(new su(p1aVar2, f, (byte) 6));
                    g0aVar.Y.k(a.o());
                    p1a p1aVar3 = g0aVar.Y;
                    p1aVar3.getClass();
                    p1aVar3.b.post(new k0a(p1aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                g0aVar.C(true);
                return;
            default:
                g0aVar.C(true);
                return;
        }
    }
}
