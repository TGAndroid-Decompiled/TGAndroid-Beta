package defpackage;

import java.util.LinkedList;
public final class g31 implements qv3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(pza pzaVar, boolean z, float f, float f2) {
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
                if (b32Var.z2 == pzaVar) {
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
                if (pzaVar == v32Var.H) {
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
                ((r15) obj2).b(0.0f);
                ((ll4) obj).run();
                return;
            case 4:
                w78 w78Var = (w78) obj2;
                ao7 ao7Var = (ao7) obj;
                LinkedList linkedList = w78Var.V;
                w78Var.U = null;
                ao7Var.A = null;
                ao7Var.A();
                if (!z) {
                    ao7Var.f = 1.0f;
                    ao7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        w78Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                dha dhaVar = (dha) obj2;
                pza pzaVar2 = (pza) obj;
                if (!z) {
                    dhaVar.A.remove(pzaVar2);
                    pzaVar.d();
                    return;
                }
                return;
            default:
                qy1 qy1Var = (qy1) obj2;
                pza pzaVar3 = (pza) obj;
                if (!z) {
                    qy1Var.A.remove(pzaVar3);
                    pzaVar.d();
                    return;
                }
                qy1Var.getClass();
                return;
        }
    }
}
