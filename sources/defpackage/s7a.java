package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class s7a implements Runnable {
    public final byte a;
    public final x7a b;

    public s7a(x7a x7aVar, byte b) {
        this.a = b;
        this.b = x7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x7a x7aVar = this.b;
        switch (b) {
            case 0:
                l9a l9aVar = x7aVar.Y;
                if (l9aVar != null && x7aVar.a0) {
                    x7aVar.a0 = false;
                    q21 q21Var = l9aVar.e;
                    Objects.requireNonNull(q21Var);
                    l9aVar.b.post(new z11(q21Var, (byte) 7));
                    return;
                } else if (!x7aVar.w && x7aVar.S != null && l9aVar == null) {
                    x7aVar.Y = new l9a(x7aVar.e, x7aVar.f, x7aVar.k(), new w7a(x7aVar));
                    m9a m9aVar = new m9a();
                    x7aVar.Z = m9aVar;
                    u7a u7aVar = x7aVar.T;
                    if (u7aVar != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = m9aVar.a;
                        if (!copyOnWriteArrayList.contains(u7aVar)) {
                            copyOnWriteArrayList.add(u7aVar);
                        }
                    }
                    x7aVar.Y.l(x7aVar.Z, null);
                    l9a l9aVar2 = x7aVar.Y;
                    float f = x7aVar.K;
                    l9aVar2.getClass();
                    l9aVar2.b.post(new gv(l9aVar2, f, (byte) 6));
                    x7aVar.Y.k(a.o());
                    l9a l9aVar3 = x7aVar.Y;
                    l9aVar3.getClass();
                    l9aVar3.b.post(new b8a(l9aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                x7aVar.C(true);
                return;
            default:
                x7aVar.C(true);
                return;
        }
    }
}
