package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class ek7 extends no9 {
    public final Context c;
    public final gk7 d;

    public ek7(gk7 gk7Var, Context context) {
        this.d = gk7Var;
        this.c = context;
    }

    @Override
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 0) {
            return ((sw6) pp9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.U;
    }

    @Override
    public final int d(int i) {
        gk7 gk7Var = this.d;
        if (gk7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != gk7Var.L && i != gk7Var.S) {
            if (i == gk7Var.O) {
                return 3;
            }
            if (i == gk7Var.P) {
                return 4;
            }
            if (i == gk7Var.R) {
                return 5;
            }
            if (i == gk7Var.T) {
                return 6;
            }
            if (i == gk7Var.Q) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.pp9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek7.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        gk7 gk7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new vn6(context, an.M(40.0f), an.M(120.0f));
                                }
                            } else {
                                view = new o94(context, 16);
                                view.setLayoutParams(new bp9(-1, 16));
                            }
                        } else {
                            view = new fk7(gk7Var, context);
                            view.setLayoutParams(new bp9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    fi0 fi0Var = new fi0(gk7Var.getResourceProvider());
                    gk7Var.g0 = fi0Var;
                    view = new dk7(this, this.c, i2, fi0Var, gk7Var.getResourceProvider());
                } else {
                    or5 or5Var = new or5(this.c, ord.A6, 16, 11, false, gk7Var.getResourceProvider());
                    or5Var.setHeight(43);
                    view = or5Var;
                }
            } else {
                gk7Var.getResourceProvider();
                view = new iva(context, (de9) null);
            }
        } else {
            sw6 sw6Var = new sw6(6, 2, gk7Var.getResourceProvider(), this.c, false);
            sw6Var.setDividerColor(ord.X6);
            view = sw6Var;
        }
        return new pp9(view);
    }
}
