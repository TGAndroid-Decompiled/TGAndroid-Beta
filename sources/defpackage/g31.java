package defpackage;

import java.util.LinkedList;
public final class g31 implements bv3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(fya fyaVar, boolean z, float f, float f2) {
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
                f32 f32Var = (f32) obj2;
                ds0 ds0Var = (ds0) obj;
                if (f32Var.z2 == fyaVar) {
                    f32Var.H1.E(1.0f);
                    f32Var.I1.E(1.0f);
                    f32Var.H1.u();
                    f32Var.I1.u();
                    f32Var.d.invalidate();
                    ds0Var.run();
                    return;
                }
                return;
            case 2:
                z32 z32Var = (z32) obj2;
                Runnable runnable = (Runnable) obj;
                if (fyaVar == z32Var.H) {
                    z32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = z32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = z32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = z32Var.s;
                        z32Var.s = true;
                        z32Var.setOffsetY(f3);
                        z32Var.h = -1.0f;
                        z32Var.s = z2;
                    }
                    z32Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 3:
                ((w05) obj2).b(0.0f);
                ((ok4) obj).run();
                return;
            case 4:
                b78 b78Var = (b78) obj2;
                kn7 kn7Var = (kn7) obj;
                LinkedList linkedList = b78Var.V;
                b78Var.U = null;
                kn7Var.A = null;
                kn7Var.z();
                if (!z) {
                    kn7Var.f = 1.0f;
                    kn7Var.z();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        b78Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                aga agaVar = (aga) obj2;
                fya fyaVar2 = (fya) obj;
                if (!z) {
                    agaVar.A.remove(fyaVar2);
                    fyaVar.d();
                    return;
                }
                return;
            default:
                uy1 uy1Var = (uy1) obj2;
                fya fyaVar3 = (fya) obj;
                if (!z) {
                    uy1Var.A.remove(fyaVar3);
                    fyaVar.d();
                    return;
                }
                uy1Var.getClass();
                return;
        }
    }
}
