package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class lb7 extends sd9 {
    public final Context c;
    public final nb7 d;

    public lb7(nb7 nb7Var, Context context) {
        this.d = nb7Var;
        this.c = context;
    }

    @Override
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 0) {
            return ((wn6) ue9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        nb7 nb7Var = this.d;
        if (nb7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != nb7Var.I && i != nb7Var.P) {
            if (i == nb7Var.L) {
                return 3;
            }
            if (i == nb7Var.M) {
                return 4;
            }
            if (i == nb7Var.O) {
                return 5;
            }
            if (i == nb7Var.Q) {
                return 6;
            }
            if (i == nb7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.ue9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lb7.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        nb7 nb7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new ff6(context, pl.M(40.0f), pl.M(120.0f));
                                }
                            } else {
                                view = new x44(context, 16);
                                view.setLayoutParams(new ge9(-1, 16));
                            }
                        } else {
                            view = new mb7(nb7Var, context);
                            view.setLayoutParams(new ge9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    mg0 mg0Var = new mg0(nb7Var.getResourceProvider());
                    nb7Var.d0 = mg0Var;
                    view = new kb7(this, this.c, i2, mg0Var, nb7Var.getResourceProvider());
                } else {
                    pj5 pj5Var = new pj5(this.c, lvb.G6, 16, 11, false, nb7Var.getResourceProvider());
                    pj5Var.setHeight(43);
                    view = pj5Var;
                }
            } else {
                nb7Var.getResourceProvider();
                view = new mja(context, (io9) null);
            }
        } else {
            wn6 wn6Var = new wn6(this.c, 6, 2, false, nb7Var.getResourceProvider());
            wn6Var.setDividerColor(lvb.d7);
            view = wn6Var;
        }
        return new ue9(view);
    }
}
