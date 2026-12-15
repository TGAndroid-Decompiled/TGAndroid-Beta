package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class ez9 implements Runnable {
    public final byte a;
    public final jz9 b;

    public ez9(jz9 jz9Var, byte b) {
        this.a = b;
        this.b = jz9Var;
    }

    @Override
    public final void run() {
        iz9 iz9Var;
        byte b = this.a;
        jz9 jz9Var = this.b;
        switch (b) {
            case 0:
                jz9Var.Q = null;
                jz9Var.J();
                return;
            default:
                boolean z = jz9Var.w;
                if (!z) {
                    p0a p0aVar = jz9Var.O;
                    if (p0aVar != null) {
                        if (jz9Var.P) {
                            jz9Var.P = false;
                            g11 g11Var = p0aVar.e;
                            Objects.requireNonNull(g11Var);
                            p0aVar.b.post(new p01(g11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    jz9Var.P = false;
                    if (!z && p0aVar == null) {
                        if (!jz9Var.G) {
                            jz9Var.G = true;
                            bm.f3(new og6(jz9Var, (byte) 3));
                        }
                        p0a p0aVar2 = new p0a(jz9Var.e, jz9Var.f, jz9Var.k(), new hz9(jz9Var));
                        jz9Var.O = p0aVar2;
                        o0a o0aVar = jz9Var.U;
                        if (o0aVar != null) {
                            iz9Var = new iz9(jz9Var, o0aVar);
                        } else {
                            iz9Var = null;
                        }
                        jz9Var.V = iz9Var;
                        p0aVar2.l(iz9Var, null);
                        p0a p0aVar3 = jz9Var.O;
                        float f = jz9Var.H;
                        p0aVar3.getClass();
                        p0aVar3.b.post(new gu(p0aVar3, f, (byte) 5));
                        jz9Var.O.k(a.o());
                        p0a p0aVar4 = jz9Var.O;
                        p0aVar4.getClass();
                        p0aVar4.b.post(new gz9(p0aVar4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
