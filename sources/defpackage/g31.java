package defpackage;

import java.util.LinkedList;
public final class g31 implements nv3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public g31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(jza jzaVar, boolean z, float f, float f2) {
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
                if (b32Var.z2 == jzaVar) {
                    b32Var.H1.E(1.0f);
                    b32Var.I1.E(1.0f);
                    b32Var.H1.u();
                    b32Var.I1.u();
                    b32Var.d.invalidate();
                    es0Var.run();
                    return;
                }
                return;
            case 2:
                v32 v32Var = (v32) obj2;
                Runnable runnable = (Runnable) obj;
                if (jzaVar == v32Var.H) {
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
                ((m15) obj2).b(0.0f);
                ((il4) obj).run();
                return;
            case 4:
                q78 q78Var = (q78) obj2;
                un7 un7Var = (un7) obj;
                LinkedList linkedList = q78Var.V;
                q78Var.U = null;
                un7Var.A = null;
                un7Var.A();
                if (!z) {
                    un7Var.f = 1.0f;
                    un7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        q78Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                xga xgaVar = (xga) obj2;
                jza jzaVar2 = (jza) obj;
                if (!z) {
                    xgaVar.A.remove(jzaVar2);
                    jzaVar.d();
                    return;
                }
                return;
            default:
                qy1 qy1Var = (qy1) obj2;
                jza jzaVar3 = (jza) obj;
                if (!z) {
                    qy1Var.A.remove(jzaVar3);
                    jzaVar.d();
                    return;
                }
                qy1Var.getClass();
                return;
        }
    }
}
