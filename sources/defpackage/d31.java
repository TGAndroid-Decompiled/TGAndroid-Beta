package defpackage;

import java.util.LinkedList;
public final class d31 implements rv3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public d31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ys0 ys0Var = (ys0) obj;
                ((f31) obj2).setInOutOffset(0.0f);
                if (!z) {
                    ys0Var.run();
                    return;
                }
                return;
            case 1:
                u22 u22Var = (u22) obj2;
                cs0 cs0Var = (cs0) obj;
                if (u22Var.z2 == l1bVar) {
                    u22Var.H1.E(1.0f);
                    u22Var.I1.E(1.0f);
                    u22Var.H1.u();
                    u22Var.I1.u();
                    u22Var.d.invalidate();
                    cs0Var.run();
                    return;
                }
                return;
            case 2:
                o32 o32Var = (o32) obj2;
                Runnable runnable = (Runnable) obj;
                if (l1bVar == o32Var.H) {
                    o32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = o32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = o32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = o32Var.s;
                        o32Var.s = true;
                        o32Var.setOffsetY(f3);
                        o32Var.h = -1.0f;
                        o32Var.s = z2;
                    }
                    o32Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 3:
                ((y15) obj2).b(0.0f);
                ((mn4) obj).run();
                return;
            case 4:
                n98 n98Var = (n98) obj2;
                cp7 cp7Var = (cp7) obj;
                LinkedList linkedList = n98Var.V;
                n98Var.U = null;
                cp7Var.A = null;
                cp7Var.A();
                if (!z) {
                    cp7Var.f = 1.0f;
                    cp7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        n98Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                zia ziaVar = (zia) obj2;
                l1b l1bVar2 = (l1b) obj;
                if (!z) {
                    ziaVar.A.remove(l1bVar2);
                    l1bVar.d();
                    return;
                }
                return;
            default:
                jy1 jy1Var = (jy1) obj2;
                l1b l1bVar3 = (l1b) obj;
                if (!z) {
                    jy1Var.A.remove(l1bVar3);
                    l1bVar.d();
                    return;
                }
                jy1Var.getClass();
                return;
        }
    }
}
