package defpackage;

import android.view.View;
public final class jv1 implements dlc {
    public final byte a;
    public final gkb b;
    public final View c;
    public final vy0 d;

    public jv1(vy0 vy0Var, gkb gkbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = gkbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        zjb zjbVar = null;
        View view = this.c;
        gkb gkbVar = this.b;
        vy0 vy0Var = this.d;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) vy0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new hk1(ov1Var, l2, (byte) 24));
                    ov1Var.dismiss();
                    gkbVar.Y(null);
                } else {
                    if ((view instanceof qma) && view.isAttachedToWindow()) {
                        zjbVar = bkb.b((qma) view);
                    }
                    gkbVar.Y(zjbVar);
                }
                bm.f3(runnable);
                return;
            default:
                h3b h3bVar = (h3b) vy0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new fqa(h3bVar, l4, (byte) 7));
                    gkbVar.Y(null);
                    k1b k1bVar = h3bVar.R2;
                    if (k1bVar != null) {
                        k1bVar.dismiss();
                        h3bVar.R2 = null;
                    }
                } else {
                    if ((view instanceof qma) && view.isAttachedToWindow()) {
                        zjbVar = bkb.b((qma) view);
                    }
                    gkbVar.Y(zjbVar);
                }
                bm.f3(runnable2);
                return;
        }
    }
}
