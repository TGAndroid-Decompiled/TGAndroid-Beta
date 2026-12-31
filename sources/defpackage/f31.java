package defpackage;

import java.util.LinkedList;
public final class f31 implements pu3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public f31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(ata ataVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ct0 ct0Var = (ct0) obj;
                ((h31) obj2).setInOutOffset(0.0f);
                if (!z) {
                    ct0Var.run();
                    return;
                }
                return;
            case 1:
                s12 s12Var = (s12) obj2;
                is0 is0Var = (is0) obj;
                if (s12Var.C2 == ataVar) {
                    s12Var.K1.D(1.0f);
                    s12Var.L1.D(1.0f);
                    s12Var.K1.u();
                    s12Var.L1.u();
                    s12Var.d.invalidate();
                    is0Var.run();
                    return;
                }
                return;
            case 2:
                l22 l22Var = (l22) obj2;
                Runnable runnable = (Runnable) obj;
                if (ataVar == l22Var.K) {
                    l22Var.K = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = l22Var.I;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = l22Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = l22Var.s;
                        l22Var.s = true;
                        l22Var.setOffsetY(f3);
                        l22Var.h = -1.0f;
                        l22Var.s = z2;
                    }
                    l22Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 3:
                ((d05) obj2).b(0.0f);
                ((lj4) obj).run();
                return;
            case 4:
                g58 g58Var = (g58) obj2;
                vk7 vk7Var = (vk7) obj;
                LinkedList linkedList = g58Var.b0;
                g58Var.a0 = null;
                vk7Var.A = null;
                vk7Var.A();
                if (!z) {
                    vk7Var.f = 1.0f;
                    vk7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        g58Var.c0.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                pba pbaVar = (pba) obj2;
                ata ataVar2 = (ata) obj;
                if (!z) {
                    pbaVar.A.remove(ataVar2);
                    ataVar.d();
                    return;
                }
                return;
            default:
                kx1 kx1Var = (kx1) obj2;
                ata ataVar3 = (ata) obj;
                if (!z) {
                    kx1Var.A.remove(ataVar3);
                    ataVar.d();
                    return;
                }
                kx1Var.getClass();
                return;
        }
    }
}
