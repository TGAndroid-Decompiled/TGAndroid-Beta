package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class ab7 extends lc9 {
    public final Context c;
    public final cb7 d;

    public ab7(cb7 cb7Var, Context context) {
        this.d = cb7Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
            return ((ln6) pd9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        cb7 cb7Var = this.d;
        if (cb7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != cb7Var.I && i != cb7Var.P) {
            if (i == cb7Var.L) {
                return 3;
            }
            if (i == cb7Var.M) {
                return 4;
            }
            if (i == cb7Var.O) {
                return 5;
            }
            if (i == cb7Var.Q) {
                return 6;
            }
            if (i == cb7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.pd9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab7.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        cb7 cb7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new ue6(context, ol.M(40.0f), ol.M(120.0f));
                                }
                            } else {
                                view = new w44(context, 16);
                                view.setLayoutParams(new bd9(-1, 16));
                            }
                        } else {
                            view = new bb7(cb7Var, context);
                            view.setLayoutParams(new bd9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    lg0 lg0Var = new lg0(cb7Var.getResourceProvider());
                    cb7Var.d0 = lg0Var;
                    view = new za7(this, this.c, i2, lg0Var, cb7Var.getResourceProvider());
                } else {
                    gj5 gj5Var = new gj5(this.c, xtb.G6, 16, 11, false, cb7Var.getResourceProvider());
                    gj5Var.setHeight(43);
                    view = gj5Var;
                }
            } else {
                cb7Var.getResourceProvider();
                view = new fia(context, (dn9) null);
            }
        } else {
            ln6 ln6Var = new ln6(this.c, 6, 2, false, cb7Var.getResourceProvider());
            ln6Var.setDividerColor(xtb.d7);
            view = ln6Var;
        }
        return new pd9(view);
    }
}
