package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class g8a implements Runnable {
    public final byte a;
    public final l8a b;

    public g8a(l8a l8aVar, byte b) {
        this.a = b;
        this.b = l8aVar;
    }

    @Override
    public final void run() {
        k8a k8aVar;
        byte b = this.a;
        l8a l8aVar = this.b;
        switch (b) {
            case 0:
                l8aVar.T = null;
                l8aVar.J();
                return;
            default:
                boolean z = l8aVar.w;
                if (!z) {
                    s9a s9aVar = l8aVar.R;
                    if (s9aVar != null) {
                        if (l8aVar.S) {
                            l8aVar.S = false;
                            w21 w21Var = s9aVar.e;
                            Objects.requireNonNull(w21Var);
                            s9aVar.b.post(new f21(w21Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    l8aVar.S = false;
                    if (!z && s9aVar == null) {
                        if (!l8aVar.J) {
                            l8aVar.J = true;
                            cn.g3(new dn6(l8aVar, (byte) 3));
                        }
                        s9a s9aVar2 = new s9a(l8aVar.e, l8aVar.f, l8aVar.k(), new j8a(l8aVar));
                        l8aVar.R = s9aVar2;
                        r9a r9aVar = l8aVar.X;
                        if (r9aVar != null) {
                            k8aVar = new k8a(l8aVar, r9aVar);
                        } else {
                            k8aVar = null;
                        }
                        l8aVar.Y = k8aVar;
                        s9aVar2.l(k8aVar, null);
                        s9a s9aVar3 = l8aVar.R;
                        float f = l8aVar.K;
                        s9aVar3.getClass();
                        s9aVar3.b.post(new iv(s9aVar3, f, (byte) 6));
                        l8aVar.R.k(a.o());
                        s9a s9aVar4 = l8aVar.R;
                        s9aVar4.getClass();
                        s9aVar4.b.post(new i8a(s9aVar4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
