package defpackage;

import android.view.View;
public final class fv1 implements umc {
    public final byte a;
    public final ulb b;
    public final View c;
    public final vy0 d;

    public fv1(vy0 vy0Var, ulb ulbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = ulbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        nlb nlbVar = null;
        View view = this.c;
        ulb ulbVar = this.b;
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
                    ulbVar.Y(null);
                } else {
                    if ((view instanceof wna) && view.isAttachedToWindow()) {
                        nlbVar = plb.b((wna) view);
                    }
                    ulbVar.Y(nlbVar);
                }
                bm.f3(runnable);
                return;
            default:
                s4b s4bVar = (s4b) vy0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new ara(s4bVar, l4, (byte) 10));
                    ulbVar.Y(null);
                    r2b r2bVar = s4bVar.U2;
                    if (r2bVar != null) {
                        r2bVar.dismiss();
                        s4bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof wna) && view.isAttachedToWindow()) {
                        nlbVar = plb.b((wna) view);
                    }
                    ulbVar.Y(nlbVar);
                }
                bm.f3(runnable2);
                return;
        }
    }
}
