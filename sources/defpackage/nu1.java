package defpackage;

import android.view.View;
public final class nu1 implements mhc {
    public final byte a;
    public final rgb b;
    public final View c;
    public final yx0 d;

    public nu1(yx0 yx0Var, rgb rgbVar, View view, byte b) {
        this.a = b;
        this.d = yx0Var;
        this.b = rgbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        kgb kgbVar = null;
        View view = this.c;
        rgb rgbVar = this.b;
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
                    rgbVar.Y(null);
                } else {
                    if ((view instanceof ija) && view.isAttachedToWindow()) {
                        kgbVar = mgb.b((ija) view);
                    }
                    rgbVar.Y(kgbVar);
                }
                gl.d3(runnable);
                return;
            default:
                tza tzaVar = (tza) yx0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new yba(tzaVar, l4, (byte) 17));
                    rgbVar.Y(null);
                    wxa wxaVar = tzaVar.Q2;
                    if (wxaVar != null) {
                        wxaVar.dismiss();
                        tzaVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof ija) && view.isAttachedToWindow()) {
                        kgbVar = mgb.b((ija) view);
                    }
                    rgbVar.Y(kgbVar);
                }
                gl.d3(runnable2);
                return;
        }
    }
}
