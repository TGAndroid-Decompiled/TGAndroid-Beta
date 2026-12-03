package defpackage;

import android.view.View;
public final class av1 implements mic {
    public final byte a;
    public final nhb b;
    public final View c;
    public final ky0 d;

    public av1(ky0 ky0Var, nhb nhbVar, View view, byte b) {
        this.a = b;
        this.d = ky0Var;
        this.b = nhbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ghb ghbVar = null;
        View view = this.c;
        nhb nhbVar = this.b;
        ky0 ky0Var = this.d;
        switch (b) {
            case 0:
                fv1 fv1Var = (fv1) ky0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ol.d3(new kk1(fv1Var, l2, (byte) 23));
                    fv1Var.dismiss();
                    nhbVar.Y(null);
                } else {
                    if ((view instanceof bka) && view.isAttachedToWindow()) {
                        ghbVar = ihb.b((bka) view);
                    }
                    nhbVar.Y(ghbVar);
                }
                ol.d3(runnable);
                return;
            default:
                p0b p0bVar = (p0b) ky0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ol.d3(new jca(p0bVar, l4, (byte) 18));
                    nhbVar.Y(null);
                    sya syaVar = p0bVar.Q2;
                    if (syaVar != null) {
                        syaVar.dismiss();
                        p0bVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof bka) && view.isAttachedToWindow()) {
                        ghbVar = ihb.b((bka) view);
                    }
                    nhbVar.Y(ghbVar);
                }
                ol.d3(runnable2);
                return;
        }
    }
}
