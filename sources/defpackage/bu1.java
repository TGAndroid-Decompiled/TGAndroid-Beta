package defpackage;

import android.view.View;
public final class bu1 implements dfc {
    public final byte a;
    public final jeb b;
    public final View c;
    public final nx0 d;

    public bu1(nx0 nx0Var, jeb jebVar, View view, byte b) {
        this.a = b;
        this.d = nx0Var;
        this.b = jebVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ceb cebVar = null;
        View view = this.c;
        jeb jebVar = this.b;
        nx0 nx0Var = this.d;
        switch (b) {
            case 0:
                gu1 gu1Var = (gu1) nx0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new lj1(gu1Var, l2, (byte) 23));
                    gu1Var.dismiss();
                    jebVar.Y(null);
                } else {
                    if ((view instanceof aha) && view.isAttachedToWindow()) {
                        cebVar = eeb.b((aha) view);
                    }
                    jebVar.Y(cebVar);
                }
                gl.d3(runnable);
                return;
            default:
                kxa kxaVar = (kxa) nx0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new x9a(kxaVar, l4, (byte) 16));
                    jebVar.Y(null);
                    nva nvaVar = kxaVar.U2;
                    if (nvaVar != null) {
                        nvaVar.dismiss();
                        kxaVar.U2 = null;
                    }
                } else {
                    if ((view instanceof aha) && view.isAttachedToWindow()) {
                        cebVar = eeb.b((aha) view);
                    }
                    jebVar.Y(cebVar);
                }
                gl.d3(runnable2);
                return;
        }
    }
}
