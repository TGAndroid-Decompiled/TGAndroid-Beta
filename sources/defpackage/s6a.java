package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class s6a implements Runnable {
    public final byte a;
    public final x6a b;

    public s6a(x6a x6aVar, byte b) {
        this.a = b;
        this.b = x6aVar;
    }

    @Override
    public final void run() {
        w6a w6aVar;
        byte b = this.a;
        x6a x6aVar = this.b;
        switch (b) {
            case 0:
                x6aVar.T = null;
                x6aVar.J();
                return;
            default:
                boolean z = x6aVar.w;
                if (!z) {
                    d8a d8aVar = x6aVar.R;
                    if (d8aVar != null) {
                        if (x6aVar.S) {
                            x6aVar.S = false;
                            w11 w11Var = d8aVar.e;
                            Objects.requireNonNull(w11Var);
                            d8aVar.b.post(new f11(w11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    x6aVar.S = false;
                    if (!z && d8aVar == null) {
                        if (!x6aVar.J) {
                            x6aVar.J = true;
                            cm.f3(new ul6(x6aVar, (byte) 3));
                        }
                        d8a d8aVar2 = new d8a(x6aVar.e, x6aVar.f, x6aVar.k(), new v6a(x6aVar));
                        x6aVar.R = d8aVar2;
                        c8a c8aVar = x6aVar.X;
                        if (c8aVar != null) {
                            w6aVar = new w6a(x6aVar, c8aVar);
                        } else {
                            w6aVar = null;
                        }
                        x6aVar.Y = w6aVar;
                        d8aVar2.l(w6aVar, null);
                        d8a d8aVar3 = x6aVar.R;
                        float f = x6aVar.K;
                        d8aVar3.getClass();
                        d8aVar3.b.post(new iu(d8aVar3, f, (byte) 6));
                        x6aVar.R.k(a.o());
                        d8a d8aVar4 = x6aVar.R;
                        d8aVar4.getClass();
                        d8aVar4.b.post(new u6a(d8aVar4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
