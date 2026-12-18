package defpackage;

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;
public final class l6a implements Runnable {
    public final byte a;
    public final q6a b;

    public l6a(q6a q6aVar, byte b) {
        this.a = b;
        this.b = q6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q6a q6aVar = this.b;
        switch (b) {
            case 0:
                d8a d8aVar = q6aVar.Y;
                if (d8aVar != null && q6aVar.a0) {
                    q6aVar.a0 = false;
                    w11 w11Var = d8aVar.e;
                    Objects.requireNonNull(w11Var);
                    d8aVar.b.post(new f11(w11Var, (byte) 7));
                    return;
                } else if (!q6aVar.w && q6aVar.S != null && d8aVar == null) {
                    q6aVar.Y = new d8a(q6aVar.e, q6aVar.f, q6aVar.k(), new p6a(q6aVar));
                    e8a e8aVar = new e8a();
                    q6aVar.Z = e8aVar;
                    n6a n6aVar = q6aVar.T;
                    if (n6aVar != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = e8aVar.a;
                        if (!copyOnWriteArrayList.contains(n6aVar)) {
                            copyOnWriteArrayList.add(n6aVar);
                        }
                    }
                    q6aVar.Y.l(q6aVar.Z, null);
                    d8a d8aVar2 = q6aVar.Y;
                    float f = q6aVar.K;
                    d8aVar2.getClass();
                    d8aVar2.b.post(new iu(d8aVar2, f, (byte) 6));
                    q6aVar.Y.k(a.o());
                    d8a d8aVar3 = q6aVar.Y;
                    d8aVar3.getClass();
                    d8aVar3.b.post(new u6a(d8aVar3, (byte) 3));
                    return;
                } else {
                    return;
                }
            case 1:
                q6aVar.C(true);
                return;
            default:
                q6aVar.C(true);
                return;
        }
    }
}
