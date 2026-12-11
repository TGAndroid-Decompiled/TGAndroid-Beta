package defpackage;

import android.view.View;
public final class gv1 implements ukc {
    public final byte a;
    public final bkb b;
    public final View c;
    public final vy0 d;

    public gv1(vy0 vy0Var, bkb bkbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = bkbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ujb ujbVar = null;
        View view = this.c;
        bkb bkbVar = this.b;
        vy0 vy0Var = this.d;
        switch (b) {
            case 0:
                lv1 lv1Var = (lv1) vy0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    am.f3(new ek1(lv1Var, l2, (byte) 24));
                    lv1Var.dismiss();
                    bkbVar.Y(null);
                } else {
                    if ((view instanceof jma) && view.isAttachedToWindow()) {
                        ujbVar = wjb.b((jma) view);
                    }
                    bkbVar.Y(ujbVar);
                }
                am.f3(runnable);
                return;
            default:
                d3b d3bVar = (d3b) vy0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    am.f3(new zpa(d3bVar, l4, (byte) 8));
                    bkbVar.Y(null);
                    e1b e1bVar = d3bVar.U2;
                    if (e1bVar != null) {
                        e1bVar.dismiss();
                        d3bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof jma) && view.isAttachedToWindow()) {
                        ujbVar = wjb.b((jma) view);
                    }
                    bkbVar.Y(ujbVar);
                }
                am.f3(runnable2);
                return;
        }
    }
}
