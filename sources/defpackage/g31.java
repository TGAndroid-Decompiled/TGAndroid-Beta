package defpackage;

import java.util.LinkedList;
public final class g31 implements pv3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(mza mzaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ct0 ct0Var = (ct0) obj;
                ((i31) obj2).setInOutOffset(0.0f);
                if (!z) {
                    ct0Var.run();
                    return;
                }
                return;
            case 1:
                b32 b32Var = (b32) obj2;
                es0 es0Var = (es0) obj;
                if (b32Var.z2 == mzaVar) {
                    b32Var.H1.F(1.0f);
                    b32Var.I1.F(1.0f);
                    b32Var.H1.v();
                    b32Var.I1.v();
                    b32Var.d.invalidate();
                    es0Var.run();
                    return;
                }
                return;
            case 2:
                v32 v32Var = (v32) obj2;
                Runnable runnable = (Runnable) obj;
                if (mzaVar == v32Var.H) {
                    v32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = v32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = v32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = v32Var.s;
                        v32Var.s = true;
                        v32Var.setOffsetY(f3);
                        v32Var.h = -1.0f;
                        v32Var.s = z2;
                    }
                    v32Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 3:
                ((o15) obj2).b(0.0f);
                ((kl4) obj).run();
                return;
            case 4:
                t78 t78Var = (t78) obj2;
                xn7 xn7Var = (xn7) obj;
                LinkedList linkedList = t78Var.V;
                t78Var.U = null;
                xn7Var.A = null;
                xn7Var.A();
                if (!z) {
                    xn7Var.f = 1.0f;
                    xn7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        t78Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                aha ahaVar = (aha) obj2;
                mza mzaVar2 = (mza) obj;
                if (!z) {
                    ahaVar.A.remove(mzaVar2);
                    mzaVar.d();
                    return;
                }
                return;
            default:
                qy1 qy1Var = (qy1) obj2;
                mza mzaVar3 = (mza) obj;
                if (!z) {
                    qy1Var.A.remove(mzaVar3);
                    mzaVar.d();
                    return;
                }
                qy1Var.getClass();
                return;
        }
    }
}
