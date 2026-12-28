package defpackage;

import android.view.View;
public final class bv1 implements a8f {
    public final byte a;
    public final xjb b;
    public final View c;
    public final dz0 d;

    public bv1(dz0 dz0Var, xjb xjbVar, View view, byte b) {
        this.a = b;
        this.d = dz0Var;
        this.b = xjbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        qjb qjbVar = null;
        View view = this.c;
        xjb xjbVar = this.b;
        dz0 dz0Var = this.d;
        switch (b) {
            case 0:
                gv1 gv1Var = (gv1) dz0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    nm.h3(new nj1(gv1Var, l2, (byte) 24));
                    gv1Var.dismiss();
                    xjbVar.Y(null);
                } else {
                    if ((view instanceof uma) && view.isAttachedToWindow()) {
                        qjbVar = sjb.b((uma) view);
                    }
                    xjbVar.Y(qjbVar);
                }
                nm.h3(runnable);
                return;
            default:
                c3b c3bVar = (c3b) dz0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    nm.h3(new mda(c3bVar, l4, (byte) 26));
                    xjbVar.Y(null);
                    c1b c1bVar = c3bVar.a3;
                    if (c1bVar != null) {
                        c1bVar.dismiss();
                        c3bVar.a3 = null;
                    }
                } else {
                    if ((view instanceof uma) && view.isAttachedToWindow()) {
                        qjbVar = sjb.b((uma) view);
                    }
                    xjbVar.Y(qjbVar);
                }
                nm.h3(runnable2);
                return;
        }
    }
}
