package defpackage;

import android.view.View;
public final class bv1 implements nic {
    public final byte a;
    public final ohb b;
    public final View c;
    public final ly0 d;

    public bv1(ly0 ly0Var, ohb ohbVar, View view, byte b) {
        this.a = b;
        this.d = ly0Var;
        this.b = ohbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        hhb hhbVar = null;
        View view = this.c;
        ohb ohbVar = this.b;
        ly0 ly0Var = this.d;
        switch (b) {
            case 0:
                gv1 gv1Var = (gv1) ly0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pl.e3(new lk1(gv1Var, l2, (byte) 23));
                    gv1Var.dismiss();
                    ohbVar.Y(null);
                } else {
                    if ((view instanceof cka) && view.isAttachedToWindow()) {
                        hhbVar = jhb.b((cka) view);
                    }
                    ohbVar.Y(hhbVar);
                }
                pl.e3(runnable);
                return;
            default:
                q0b q0bVar = (q0b) ly0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pl.e3(new kca(q0bVar, l4, (byte) 18));
                    ohbVar.Y(null);
                    tya tyaVar = q0bVar.Q2;
                    if (tyaVar != null) {
                        tyaVar.dismiss();
                        q0bVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof cka) && view.isAttachedToWindow()) {
                        hhbVar = jhb.b((cka) view);
                    }
                    ohbVar.Y(hhbVar);
                }
                pl.e3(runnable2);
                return;
        }
    }
}
