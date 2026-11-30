package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class g97 extends qa9 {
    public final Context c;
    public final i97 d;

    public g97(i97 i97Var, Context context) {
        this.d = i97Var;
        this.c = context;
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 0) {
            return ((ul6) ub9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        i97 i97Var = this.d;
        if (i97Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != i97Var.I && i != i97Var.P) {
            if (i == i97Var.L) {
                return 3;
            }
            if (i == i97Var.M) {
                return 4;
            }
            if (i == i97Var.O) {
                return 5;
            }
            if (i == i97Var.Q) {
                return 6;
            }
            if (i == i97Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.ub9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g97.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        i97 i97Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new cd6(context, hl.M(40.0f), hl.M(120.0f));
                                }
                            } else {
                                view = new f34(context, 16);
                                view.setLayoutParams(new gb9(-1, 16));
                            }
                        } else {
                            view = new h97(i97Var, context);
                            view.setLayoutParams(new gb9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    of0 of0Var = new of0(i97Var.getResourceProvider());
                    i97Var.d0 = of0Var;
                    view = new f97(this, this.c, i2, of0Var, i97Var.getResourceProvider());
                } else {
                    oh5 oh5Var = new oh5(this.c, xrb.G6, 16, 11, false, i97Var.getResourceProvider());
                    oh5Var.setHeight(43);
                    view = oh5Var;
                }
            } else {
                i97Var.getResourceProvider();
                view = new kga(context, (jl9) null);
            }
        } else {
            ul6 ul6Var = new ul6(this.c, 6, 2, false, i97Var.getResourceProvider());
            ul6Var.setDividerColor(xrb.d7);
            view = ul6Var;
        }
        return new ub9(view);
    }
}
