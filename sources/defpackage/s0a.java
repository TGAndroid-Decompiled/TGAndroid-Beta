package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class s0a implements Runnable {
    public final byte a;
    public final x0a b;

    public s0a(x0a x0aVar, byte b) {
        this.a = b;
        this.b = x0aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x0a x0aVar = this.b;
        switch (b) {
            case 0:
                k2a k2aVar = x0aVar.V;
                if (k2aVar != null && x0aVar.X) {
                    x0aVar.X = false;
                    d11 d11Var = k2aVar.e;
                    Objects.requireNonNull(d11Var);
                    k2aVar.b.post(new m01(d11Var, (byte) 7));
                    return;
                } else if (!x0aVar.w && x0aVar.P != null && k2aVar == null) {
                    x0aVar.V = new k2a(x0aVar.e, x0aVar.f, x0aVar.k(), new w0a(x0aVar));
                    l2a l2aVar = new l2a();
                    x0aVar.W = l2aVar;
                    u0a u0aVar = x0aVar.Q;
                    if (u0aVar != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = l2aVar.a;
                        if (!copyOnWriteArrayList.contains(u0aVar)) {
                            copyOnWriteArrayList.add(u0aVar);
                        }
                    }
                    x0aVar.V.l(x0aVar.W, null);
                    k2a k2aVar2 = x0aVar.V;
                    float f = x0aVar.H;
                    k2aVar2.getClass();
                    k2aVar2.b.post(new gu(k2aVar2, f, (byte) 5));
                    x0aVar.V.k(a.o());
                    k2a k2aVar3 = x0aVar.V;
                    k2aVar3.getClass();
                    k2aVar3.b.post(new b1a(k2aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                x0aVar.C(true);
                return;
            default:
                x0aVar.C(true);
                return;
        }
    }
}
