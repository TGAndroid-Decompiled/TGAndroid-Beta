package defpackage;

import android.view.View;
public final class bv1 implements rbf {
    public final byte a;
    public final rlb b;
    public final View c;
    public final dz0 d;

    public bv1(dz0 dz0Var, rlb rlbVar, View view, byte b) {
        this.a = b;
        this.d = dz0Var;
        this.b = rlbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        llb llbVar = null;
        View view = this.c;
        rlb rlbVar = this.b;
        dz0 dz0Var = this.d;
        switch (b) {
            case 0:
                gv1 gv1Var = (gv1) dz0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    nm.h3(new oj1(gv1Var, l2, (byte) 24));
                    gv1Var.dismiss();
                    rlbVar.Y(null);
                } else {
                    if ((view instanceof qoa) && view.isAttachedToWindow()) {
                        llbVar = nlb.b((qoa) view);
                    }
                    rlbVar.Y(llbVar);
                }
                nm.h3(runnable);
                return;
            default:
                v4b v4bVar = (v4b) dz0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    nm.h3(new o1b(v4bVar, l4, (byte) 1));
                    rlbVar.Y(null);
                    v2b v2bVar = v4bVar.a3;
                    if (v2bVar != null) {
                        v2bVar.dismiss();
                        v4bVar.a3 = null;
                    }
                } else {
                    if ((view instanceof qoa) && view.isAttachedToWindow()) {
                        llbVar = nlb.b((qoa) view);
                    }
                    rlbVar.Y(llbVar);
                }
                nm.h3(runnable2);
                return;
        }
    }
}
