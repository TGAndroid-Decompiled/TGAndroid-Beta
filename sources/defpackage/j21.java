package defpackage;

import java.util.LinkedList;
public final class j21 implements xt3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public j21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(qua quaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                gs0 gs0Var = (gs0) obj;
                ((l21) obj2).setInOutOffset(0.0f);
                if (!z) {
                    gs0Var.run();
                    return;
                }
                return;
            case 1:
                j22 j22Var = (j22) obj2;
                gr0 gr0Var = (gr0) obj;
                if (j22Var.z2 == quaVar) {
                    j22Var.H1.E(1.0f);
                    j22Var.I1.E(1.0f);
                    j22Var.H1.t();
                    j22Var.I1.t();
                    j22Var.d.invalidate();
                    gr0Var.run();
                    return;
                }
                return;
            case 2:
                d32 d32Var = (d32) obj2;
                Runnable runnable = (Runnable) obj;
                if (quaVar == d32Var.H) {
                    d32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = d32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = d32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = d32Var.s;
                        d32Var.s = true;
                        d32Var.setOffsetY(f3);
                        d32Var.h = -1.0f;
                        d32Var.s = z2;
                    }
                    d32Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 3:
                ((ny4) obj2).b(0.0f);
                ((lj4) obj).run();
                return;
            case 4:
                l38 l38Var = (l38) obj2;
                sk7 sk7Var = (sk7) obj;
                LinkedList linkedList = l38Var.V;
                l38Var.U = null;
                sk7Var.C = null;
                sk7Var.x();
                if (!z) {
                    sk7Var.h = 1.0f;
                    sk7Var.x();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        l38Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                uca ucaVar = (uca) obj2;
                qua quaVar2 = (qua) obj;
                if (!z) {
                    ucaVar.z.remove(quaVar2);
                    quaVar.d();
                    return;
                }
                return;
            default:
                xx1 xx1Var = (xx1) obj2;
                qua quaVar3 = (qua) obj;
                if (!z) {
                    xx1Var.z.remove(quaVar3);
                    quaVar.d();
                    return;
                }
                xx1Var.getClass();
                return;
        }
    }
}
