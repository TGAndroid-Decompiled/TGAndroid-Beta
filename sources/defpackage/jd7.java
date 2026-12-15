package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class jd7 extends cg9 {
    public final Context c;
    public final ld7 d;

    public jd7(ld7 ld7Var, Context context) {
        this.d = ld7Var;
        this.c = context;
    }

    @Override
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
            return ((eq6) eh9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        ld7 ld7Var = this.d;
        if (ld7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != ld7Var.I && i != ld7Var.P) {
            if (i == ld7Var.L) {
                return 3;
            }
            if (i == ld7Var.M) {
                return 4;
            }
            if (i == ld7Var.O) {
                return 5;
            }
            if (i == ld7Var.Q) {
                return 6;
            }
            if (i == ld7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.eh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd7.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        ld7 ld7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new mh6(context, bm.M(40.0f), bm.M(120.0f));
                                }
                            } else {
                                view = new t54(context, 16);
                                view.setLayoutParams(new qg9(-1, 16));
                            }
                        } else {
                            view = new kd7(ld7Var, context);
                            view.setLayoutParams(new qg9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    wg0 wg0Var = new wg0(ld7Var.getResourceProvider());
                    ld7Var.d0 = wg0Var;
                    view = new id7(this, this.c, i2, wg0Var, ld7Var.getResourceProvider());
                } else {
                    vl5 vl5Var = new vl5(this.c, cyb.A6, 16, 11, false, ld7Var.getResourceProvider());
                    vl5Var.setHeight(43);
                    view = vl5Var;
                }
            } else {
                ld7Var.getResourceProvider();
                view = new zla(context, (ps9) null);
            }
        } else {
            eq6 eq6Var = new eq6(this.c, 6, 2, false, ld7Var.getResourceProvider());
            eq6Var.setDividerColor(cyb.X6);
            view = eq6Var;
        }
        return new eh9(view);
    }
}
