package defpackage;

import android.view.View;
public final class qw1 implements nhe {
    public final byte a;
    public final lvb b;
    public final View c;
    public final d01 d;

    public qw1(d01 d01Var, lvb lvbVar, View view, byte b) {
        this.a = b;
        this.d = d01Var;
        this.b = lvbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        fvb fvbVar = null;
        View view = this.c;
        lvb lvbVar = this.b;
        d01 d01Var = this.d;
        switch (b) {
            case 0:
                vw1 vw1Var = (vw1) d01Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    an.h3(new xk1(vw1Var, l2, (byte) 24));
                    vw1Var.dismiss();
                    lvbVar.Y(null);
                } else {
                    if ((view instanceof exa) && view.isAttachedToWindow()) {
                        fvbVar = hvb.b((exa) view);
                    }
                    lvbVar.Y(fvbVar);
                }
                an.h3(runnable);
                return;
            default:
                geb gebVar = (geb) d01Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    an.h3(new jbb(gebVar, l4, (byte) 0));
                    lvbVar.Y(null);
                    ecb ecbVar = gebVar.a3;
                    if (ecbVar != null) {
                        ecbVar.dismiss();
                        gebVar.a3 = null;
                    }
                } else {
                    if ((view instanceof exa) && view.isAttachedToWindow()) {
                        fvbVar = hvb.b((exa) view);
                    }
                    lvbVar.Y(fvbVar);
                }
                an.h3(runnable2);
                return;
        }
    }
}
