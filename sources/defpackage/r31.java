package defpackage;

import java.util.LinkedList;
public final class r31 implements fw3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public r31(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(sza szaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nt0 nt0Var = (nt0) obj;
                ((t31) obj2).setInOutOffset(0.0f);
                if (!z) {
                    nt0Var.run();
                    return;
                }
                return;
            case 1:
                w22 w22Var = (w22) obj2;
                rs0 rs0Var = (rs0) obj;
                if (w22Var.C2 == szaVar) {
                    w22Var.K1.D(1.0f);
                    w22Var.L1.D(1.0f);
                    w22Var.K1.u();
                    w22Var.L1.u();
                    w22Var.d.invalidate();
                    rs0Var.run();
                    return;
                }
                return;
            case 2:
                p32 p32Var = (p32) obj2;
                Runnable runnable = (Runnable) obj;
                if (szaVar == p32Var.K) {
                    p32Var.K = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = p32Var.I;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = p32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = p32Var.s;
                        p32Var.s = true;
                        p32Var.setOffsetY(f3);
                        p32Var.h = -1.0f;
                        p32Var.s = z2;
                    }
                    p32Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 3:
                ((t25) obj2).b(0.0f);
                ((al4) obj).run();
                return;
            case 4:
                r98 r98Var = (r98) obj2;
                bp7 bp7Var = (bp7) obj;
                LinkedList linkedList = r98Var.b0;
                r98Var.a0 = null;
                bp7Var.A = null;
                bp7Var.A();
                if (!z) {
                    bp7Var.f = 1.0f;
                    bp7Var.A();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        r98Var.c0.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                wha whaVar = (wha) obj2;
                sza szaVar2 = (sza) obj;
                if (!z) {
                    whaVar.A.remove(szaVar2);
                    szaVar.d();
                    return;
                }
                return;
            default:
                ly1 ly1Var = (ly1) obj2;
                sza szaVar3 = (sza) obj;
                if (!z) {
                    ly1Var.A.remove(szaVar3);
                    szaVar.d();
                    return;
                }
                ly1Var.getClass();
                return;
        }
    }
}
