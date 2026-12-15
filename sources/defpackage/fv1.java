package defpackage;

import android.view.View;
public final class fv1 implements wmc {
    public final byte a;
    public final xlb b;
    public final View c;
    public final vy0 d;

    public fv1(vy0 vy0Var, xlb xlbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = xlbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        qlb qlbVar = null;
        View view = this.c;
        xlb xlbVar = this.b;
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
                    xlbVar.Y(null);
                } else {
                    if ((view instanceof xna) && view.isAttachedToWindow()) {
                        qlbVar = slb.b((xna) view);
                    }
                    xlbVar.Y(qlbVar);
                }
                bm.f3(runnable);
                return;
            default:
                t4b t4bVar = (t4b) vy0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new bra(t4bVar, l4, (byte) 10));
                    xlbVar.Y(null);
                    s2b s2bVar = t4bVar.U2;
                    if (s2bVar != null) {
                        s2bVar.dismiss();
                        t4bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof xna) && view.isAttachedToWindow()) {
                        qlbVar = slb.b((xna) view);
                    }
                    xlbVar.Y(qlbVar);
                }
                bm.f3(runnable2);
                return;
        }
    }
}
