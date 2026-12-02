package defpackage;

import java.util.LinkedList;
public final class v21 implements ru3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public v21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ss0 ss0Var = (ss0) obj;
                ((x21) obj2).setInOutOffset(0.0f);
                if (!z) {
                    ss0Var.run();
                    return;
                }
                return;
            case 1:
                w22 w22Var = (w22) obj2;
                sr0 sr0Var = (sr0) obj;
                if (w22Var.z2 == nvaVar) {
                    w22Var.H1.C(1.0f);
                    w22Var.I1.C(1.0f);
                    w22Var.H1.t();
                    w22Var.I1.t();
                    w22Var.d.invalidate();
                    sr0Var.run();
                    return;
                }
                return;
            case 2:
                q32 q32Var = (q32) obj2;
                Runnable runnable = (Runnable) obj;
                if (nvaVar == q32Var.H) {
                    q32Var.H = null;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Runnable runnable2 = q32Var.F;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                    float f3 = q32Var.h;
                    if (f3 != -1.0f) {
                        boolean z2 = q32Var.s;
                        q32Var.s = true;
                        q32Var.setOffsetY(f3);
                        q32Var.h = -1.0f;
                        q32Var.s = z2;
                    }
                    q32Var.n = -2.1474836E9f;
                    return;
                }
                return;
            case 3:
                ((iz4) obj2).b(0.0f);
                ((vl4) obj).run();
                return;
            case 4:
                e48 e48Var = (e48) obj2;
                nl7 nl7Var = (nl7) obj;
                LinkedList linkedList = e48Var.V;
                e48Var.U = null;
                nl7Var.w = null;
                nl7Var.z();
                if (!z) {
                    nl7Var.f = 1.0f;
                    nl7Var.z();
                    if (!linkedList.isEmpty()) {
                        ((Runnable) linkedList.poll()).run();
                        e48Var.W.poll();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                nda ndaVar = (nda) obj2;
                nva nvaVar2 = (nva) obj;
                if (!z) {
                    ndaVar.z.remove(nvaVar2);
                    nvaVar.d();
                    return;
                }
                return;
            default:
                ky1 ky1Var = (ky1) obj2;
                nva nvaVar3 = (nva) obj;
                if (!z) {
                    ky1Var.z.remove(nvaVar3);
                    nvaVar.d();
                    return;
                }
                ky1Var.getClass();
                return;
        }
    }
}
