package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class az9 implements Runnable {
    public final byte a;
    public final fz9 b;

    public az9(fz9 fz9Var, byte b) {
        this.a = b;
        this.b = fz9Var;
    }

    @Override
    public final void run() {
        ez9 ez9Var;
        byte b = this.a;
        fz9 fz9Var = this.b;
        switch (b) {
            case 0:
                fz9Var.Q = null;
                fz9Var.J();
                return;
            default:
                boolean z = fz9Var.w;
                if (!z) {
                    l0a l0aVar = fz9Var.O;
                    if (l0aVar != null) {
                        if (fz9Var.P) {
                            fz9Var.P = false;
                            g11 g11Var = l0aVar.e;
                            Objects.requireNonNull(g11Var);
                            l0aVar.b.post(new p01(g11Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    fz9Var.P = false;
                    if (!z && l0aVar == null) {
                        if (!fz9Var.G) {
                            fz9Var.G = true;
                            bm.f3(new lg6(fz9Var, (byte) 3));
                        }
                        l0a l0aVar2 = new l0a(fz9Var.e, fz9Var.f, fz9Var.k(), new dz9(fz9Var));
                        fz9Var.O = l0aVar2;
                        k0a k0aVar = fz9Var.U;
                        if (k0aVar != null) {
                            ez9Var = new ez9(fz9Var, k0aVar);
                        } else {
                            ez9Var = null;
                        }
                        fz9Var.V = ez9Var;
                        l0aVar2.l(ez9Var, null);
                        l0a l0aVar3 = fz9Var.O;
                        float f = fz9Var.H;
                        l0aVar3.getClass();
                        l0aVar3.b.post(new gu(l0aVar3, f, (byte) 5));
                        fz9Var.O.k(a.o());
                        l0a l0aVar4 = fz9Var.O;
                        l0aVar4.getClass();
                        l0aVar4.b.post(new cz9(l0aVar4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
