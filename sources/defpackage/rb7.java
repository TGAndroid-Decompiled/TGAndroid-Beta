package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class rb7 extends be9 {
    public final Context c;
    public final tb7 d;

    public rb7(tb7 tb7Var, Context context) {
        this.d = tb7Var;
        this.c = context;
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
            return ((co6) ef9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        tb7 tb7Var = this.d;
        if (tb7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != tb7Var.I && i != tb7Var.P) {
            if (i == tb7Var.L) {
                return 3;
            }
            if (i == tb7Var.M) {
                return 4;
            }
            if (i == tb7Var.O) {
                return 5;
            }
            if (i == tb7Var.Q) {
                return 6;
            }
            if (i == tb7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.ef9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb7.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        tb7 tb7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new kf6(context, ul.M(40.0f), ul.M(120.0f));
                                }
                            } else {
                                view = new b54(context, 16);
                                view.setLayoutParams(new qe9(-1, 16));
                            }
                        } else {
                            view = new sb7(tb7Var, context);
                            view.setLayoutParams(new qe9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    rg0 rg0Var = new rg0(tb7Var.getResourceProvider());
                    tb7Var.d0 = rg0Var;
                    view = new qb7(this, this.c, i2, rg0Var, tb7Var.getResourceProvider());
                } else {
                    vj5 vj5Var = new vj5(this.c, svb.G6, 16, 11, false, tb7Var.getResourceProvider());
                    vj5Var.setHeight(43);
                    view = vj5Var;
                }
            } else {
                tb7Var.getResourceProvider();
                view = new xja(context, (to9) null);
            }
        } else {
            co6 co6Var = new co6(this.c, 6, 2, false, tb7Var.getResourceProvider());
            co6Var.setDividerColor(svb.d7);
            view = co6Var;
        }
        return new ef9(view);
    }
}
