package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class i0a implements Runnable {
    public final byte a;
    public final m0a b;

    public i0a(m0a m0aVar, byte b) {
        this.a = b;
        this.b = m0aVar;
    }

    @Override
    public final void run() {
        l0a l0aVar;
        byte b = this.a;
        m0a m0aVar = this.b;
        switch (b) {
            case 0:
                m0aVar.T = null;
                m0aVar.J();
                return;
            default:
                boolean z = m0aVar.w;
                if (!z) {
                    p1a p1aVar = m0aVar.R;
                    if (p1aVar != null) {
                        if (m0aVar.S) {
                            m0aVar.S = false;
                            p11 p11Var = p1aVar.e;
                            Objects.requireNonNull(p11Var);
                            p1aVar.b.post(new y01(p11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    m0aVar.S = false;
                    if (!z && p1aVar == null) {
                        if (!m0aVar.J) {
                            m0aVar.J = true;
                            nm.h3(new ug6(m0aVar, (byte) 3));
                        }
                        p1a p1aVar2 = new p1a(m0aVar.e, m0aVar.f, m0aVar.k(), new h39(m0aVar, (byte) 10));
                        m0aVar.R = p1aVar2;
                        o1a o1aVar = m0aVar.X;
                        if (o1aVar != null) {
                            l0aVar = new l0a(m0aVar, o1aVar);
                        } else {
                            l0aVar = null;
                        }
                        m0aVar.Y = l0aVar;
                        p1aVar2.l(l0aVar, null);
                        p1a p1aVar3 = m0aVar.R;
                        float f = m0aVar.K;
                        p1aVar3.getClass();
                        p1aVar3.b.post(new su(p1aVar3, f, (byte) 6));
                        m0aVar.R.k(a.o());
                        p1a p1aVar4 = m0aVar.R;
                        p1aVar4.getClass();
                        p1aVar4.b.post(new k0a(p1aVar4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
