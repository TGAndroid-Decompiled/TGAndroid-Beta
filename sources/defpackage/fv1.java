package defpackage;

import android.view.View;
public final class fv1 implements nmc {
    public final byte a;
    public final nlb b;
    public final View c;
    public final vy0 d;

    public fv1(vy0 vy0Var, nlb nlbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = nlbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        glb glbVar = null;
        View view = this.c;
        nlb nlbVar = this.b;
        vy0 vy0Var = this.d;
        switch (b) {
            case 0:
                kv1 kv1Var = (kv1) vy0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new hk1(kv1Var, l2, (byte) 22));
                    kv1Var.dismiss();
                    nlbVar.Y(null);
                } else {
                    if ((view instanceof tna) && view.isAttachedToWindow()) {
                        glbVar = ilb.b((tna) view);
                    }
                    nlbVar.Y(glbVar);
                }
                bm.f3(runnable);
                return;
            default:
                p4b p4bVar = (p4b) vy0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new hra(p4bVar, l4, (byte) 9));
                    nlbVar.Y(null);
                    o2b o2bVar = p4bVar.U2;
                    if (o2bVar != null) {
                        o2bVar.dismiss();
                        p4bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof tna) && view.isAttachedToWindow()) {
                        glbVar = ilb.b((tna) view);
                    }
                    nlbVar.Y(glbVar);
                }
                bm.f3(runnable2);
                return;
        }
    }
}
