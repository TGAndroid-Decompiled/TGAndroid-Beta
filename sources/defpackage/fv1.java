package defpackage;

import android.view.View;
public final class fv1 implements zmc {
    public final byte a;
    public final zlb b;
    public final View c;
    public final vy0 d;

    public fv1(vy0 vy0Var, zlb zlbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = zlbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        slb slbVar = null;
        View view = this.c;
        zlb zlbVar = this.b;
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
                    zlbVar.Y(null);
                } else {
                    if ((view instanceof zna) && view.isAttachedToWindow()) {
                        slbVar = ulb.b((zna) view);
                    }
                    zlbVar.Y(slbVar);
                }
                bm.f3(runnable);
                return;
            default:
                v4b v4bVar = (v4b) vy0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new dra(v4bVar, l4, (byte) 10));
                    zlbVar.Y(null);
                    u2b u2bVar = v4bVar.U2;
                    if (u2bVar != null) {
                        u2bVar.dismiss();
                        v4bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof zna) && view.isAttachedToWindow()) {
                        slbVar = ulb.b((zna) view);
                    }
                    zlbVar.Y(slbVar);
                }
                bm.f3(runnable2);
                return;
        }
    }
}
