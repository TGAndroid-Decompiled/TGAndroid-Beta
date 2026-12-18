package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class cj7 extends an9 {
    public final Context c;
    public final ej7 d;

    public cj7(ej7 ej7Var, Context context) {
        this.d = ej7Var;
        this.c = context;
    }

    @Override
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 0) {
            return ((ov6) co9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.U;
    }

    @Override
    public final int d(int i) {
        ej7 ej7Var = this.d;
        if (ej7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != ej7Var.L && i != ej7Var.S) {
            if (i == ej7Var.O) {
                return 3;
            }
            if (i == ej7Var.P) {
                return 4;
            }
            if (i == ej7Var.R) {
                return 5;
            }
            if (i == ej7Var.T) {
                return 6;
            }
            if (i == ej7Var.Q) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.co9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj7.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        ej7 ej7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new tm6(context, cm.M(40.0f), cm.M(120.0f));
                                }
                            } else {
                                view = new n84(context, 16);
                                view.setLayoutParams(new on9(-1, 16));
                            }
                        } else {
                            view = new dj7(ej7Var, context);
                            view.setLayoutParams(new on9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    hh0 hh0Var = new hh0(ej7Var.getResourceProvider());
                    ej7Var.g0 = hh0Var;
                    view = new bj7(this, this.c, i2, hh0Var, ej7Var.getResourceProvider());
                } else {
                    qq5 qq5Var = new qq5(this.c, j6c.A6, 16, 11, false, ej7Var.getResourceProvider());
                    qq5Var.setHeight(43);
                    view = qq5Var;
                }
            } else {
                ej7Var.getResourceProvider();
                view = new aua(context, (le9) null);
            }
        } else {
            ov6 ov6Var = new ov6(this.c, 6, 2, false, ej7Var.getResourceProvider());
            ov6Var.setDividerColor(j6c.X6);
            view = ov6Var;
        }
        return new co9(view);
    }
}
