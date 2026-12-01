package defpackage;

import android.view.View;
public final class nu1 implements shc {
    public final byte a;
    public final vgb b;
    public final View c;
    public final yx0 d;

    public nu1(yx0 yx0Var, vgb vgbVar, View view, byte b) {
        this.a = b;
        this.d = yx0Var;
        this.b = vgbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ogb ogbVar = null;
        View view = this.c;
        vgb vgbVar = this.b;
        yx0 yx0Var = this.d;
        switch (b) {
            case 0:
                su1 su1Var = (su1) yx0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new xj1(su1Var, l2, (byte) 23));
                    su1Var.dismiss();
                    vgbVar.Y(null);
                } else {
                    if ((view instanceof mja) && view.isAttachedToWindow()) {
                        ogbVar = qgb.b((mja) view);
                    }
                    vgbVar.Y(ogbVar);
                }
                gl.d3(runnable);
                return;
            default:
                xza xzaVar = (xza) yx0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new vba(xzaVar, l4, (byte) 18));
                    vgbVar.Y(null);
                    aya ayaVar = xzaVar.Q2;
                    if (ayaVar != null) {
                        ayaVar.dismiss();
                        xzaVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof mja) && view.isAttachedToWindow()) {
                        ogbVar = qgb.b((mja) view);
                    }
                    vgbVar.Y(ogbVar);
                }
                gl.d3(runnable2);
                return;
        }
    }
}
