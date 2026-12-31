package defpackage;

import android.view.View;
public final class du1 implements vjf {
    public final byte a;
    public final neb b;
    public final View c;
    public final sy0 d;

    public du1(sy0 sy0Var, neb nebVar, View view, byte b) {
        this.a = b;
        this.d = sy0Var;
        this.b = nebVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        heb hebVar = null;
        View view = this.c;
        neb nebVar = this.b;
        sy0 sy0Var = this.d;
        switch (b) {
            case 0:
                fu1 fu1Var = (fu1) sy0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pm.h3(new xi1(fu1Var, l2, (byte) 24));
                    fu1Var.dismiss();
                    nebVar.Y(null);
                } else {
                    if ((view instanceof eia) && view.isAttachedToWindow()) {
                        hebVar = jeb.b((eia) view);
                    }
                    nebVar.Y(hebVar);
                }
                pm.h3(runnable);
                return;
            default:
                zxa zxaVar = (zxa) sy0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pm.h3(new jua(zxaVar, l4, (byte) 2));
                    nebVar.Y(null);
                    v vVar = zxaVar.a3;
                    if (vVar != null) {
                        vVar.dismiss();
                        zxaVar.a3 = null;
                    }
                } else {
                    if ((view instanceof eia) && view.isAttachedToWindow()) {
                        hebVar = jeb.b((eia) view);
                    }
                    nebVar.Y(hebVar);
                }
                pm.h3(runnable2);
                return;
        }
    }
}
