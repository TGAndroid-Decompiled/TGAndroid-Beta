package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class g7a implements Runnable {
    public final byte a;
    public final l7a b;

    public g7a(l7a l7aVar, byte b) {
        this.a = b;
        this.b = l7aVar;
    }

    @Override
    public final void run() {
        k7a k7aVar;
        byte b = this.a;
        l7a l7aVar = this.b;
        switch (b) {
            case 0:
                l7aVar.T = null;
                l7aVar.J();
                return;
            default:
                boolean z = l7aVar.w;
                if (!z) {
                    s8a s8aVar = l7aVar.R;
                    if (s8aVar != null) {
                        if (l7aVar.S) {
                            l7aVar.S = false;
                            u21 u21Var = s8aVar.e;
                            Objects.requireNonNull(u21Var);
                            s8aVar.b.post(new d21(u21Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    l7aVar.S = false;
                    if (!z && s8aVar == null) {
                        if (!l7aVar.J) {
                            l7aVar.J = true;
                            cn.g3(new an6(l7aVar, (byte) 3));
                        }
                        s8a s8aVar2 = new s8a(l7aVar.e, l7aVar.f, l7aVar.k(), new j7a(l7aVar));
                        l7aVar.R = s8aVar2;
                        r8a r8aVar = l7aVar.X;
                        if (r8aVar != null) {
                            k7aVar = new k7a(l7aVar, r8aVar);
                        } else {
                            k7aVar = null;
                        }
                        l7aVar.Y = k7aVar;
                        s8aVar2.l(k7aVar, null);
                        s8a s8aVar3 = l7aVar.R;
                        float f = l7aVar.K;
                        s8aVar3.getClass();
                        s8aVar3.b.post(new iv(s8aVar3, f, (byte) 6));
                        l7aVar.R.k(a.o());
                        s8a s8aVar4 = l7aVar.R;
                        s8aVar4.getClass();
                        s8aVar4.b.post(new i7a(s8aVar4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
