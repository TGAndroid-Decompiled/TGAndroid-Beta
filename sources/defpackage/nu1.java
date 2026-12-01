package defpackage;

import android.view.View;
public final class nu1 implements phc {
    public final byte a;
    public final ugb b;
    public final View c;
    public final yx0 d;

    public nu1(yx0 yx0Var, ugb ugbVar, View view, byte b) {
        this.a = b;
        this.d = yx0Var;
        this.b = ugbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ngb ngbVar = null;
        View view = this.c;
        ugb ugbVar = this.b;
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
                    ugbVar.Y(null);
                } else {
                    if ((view instanceof lja) && view.isAttachedToWindow()) {
                        ngbVar = pgb.b((lja) view);
                    }
                    ugbVar.Y(ngbVar);
                }
                gl.d3(runnable);
                return;
            default:
                wza wzaVar = (wza) yx0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new bca(wzaVar, l4, (byte) 17));
                    ugbVar.Y(null);
                    zxa zxaVar = wzaVar.Q2;
                    if (zxaVar != null) {
                        zxaVar.dismiss();
                        wzaVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof lja) && view.isAttachedToWindow()) {
                        ngbVar = pgb.b((lja) view);
                    }
                    ugbVar.Y(ngbVar);
                }
                gl.d3(runnable2);
                return;
        }
    }
}
