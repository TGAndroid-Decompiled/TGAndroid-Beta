package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class md7 extends fg9 {
    public final Context c;
    public final od7 d;

    public md7(od7 od7Var, Context context) {
        this.d = od7Var;
        this.c = context;
    }

    @Override
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof hq6) {
            ((hq6) view).a();
        }
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 0) {
            return ((hq6) hh9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        od7 od7Var = this.d;
        if (od7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != od7Var.I && i != od7Var.P) {
            if (i == od7Var.L) {
                return 3;
            }
            if (i == od7Var.M) {
                return 4;
            }
            if (i == od7Var.O) {
                return 5;
            }
            if (i == od7Var.Q) {
                return 6;
            }
            if (i == od7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.hh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md7.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        od7 od7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new ph6(context, bm.M(40.0f), bm.M(120.0f));
                                }
                            } else {
                                view = new u54(context, 16);
                                view.setLayoutParams(new tg9(-1, 16));
                            }
                        } else {
                            view = new nd7(od7Var, context);
                            view.setLayoutParams(new tg9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    wg0 wg0Var = new wg0(od7Var.getResourceProvider());
                    od7Var.d0 = wg0Var;
                    view = new ld7(this, this.c, i2, wg0Var, od7Var.getResourceProvider());
                } else {
                    yl5 yl5Var = new yl5(this.c, gyb.A6, 16, 11, false, od7Var.getResourceProvider());
                    yl5Var.setHeight(43);
                    view = yl5Var;
                }
            } else {
                od7Var.getResourceProvider();
                view = new cma(context, (ss9) null);
            }
        } else {
            hq6 hq6Var = new hq6(this.c, 6, 2, false, od7Var.getResourceProvider());
            hq6Var.setDividerColor(gyb.X6);
            view = hq6Var;
        }
        return new hh9(view);
    }
}
