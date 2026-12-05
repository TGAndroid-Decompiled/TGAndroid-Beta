package defpackage;

import android.view.View;
public final class av1 implements ckc {
    public final byte a;
    public final bjb b;
    public final View c;
    public final ly0 d;

    public av1(ly0 ly0Var, bjb bjbVar, View view, byte b) {
        this.a = b;
        this.d = ly0Var;
        this.b = bjbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        uib uibVar = null;
        View view = this.c;
        bjb bjbVar = this.b;
        ly0 ly0Var = this.d;
        switch (b) {
            case 0:
                fv1 fv1Var = (fv1) ly0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pl.e3(new kk1(fv1Var, l2, (byte) 23));
                    fv1Var.dismiss();
                    bjbVar.Y(null);
                } else {
                    if ((view instanceof ila) && view.isAttachedToWindow()) {
                        uibVar = wib.b((ila) view);
                    }
                    bjbVar.Y(uibVar);
                }
                pl.e3(runnable);
                return;
            default:
                d2b d2bVar = (d2b) ly0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pl.e3(new r3a(d2bVar, l4, (byte) 29));
                    bjbVar.Y(null);
                    g0b g0bVar = d2bVar.Q2;
                    if (g0bVar != null) {
                        g0bVar.dismiss();
                        d2bVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof ila) && view.isAttachedToWindow()) {
                        uibVar = wib.b((ila) view);
                    }
                    bjbVar.Y(uibVar);
                }
                pl.e3(runnable2);
                return;
        }
    }
}
