package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class he7 extends bh9 {
    public final Context c;
    public final je7 d;

    public he7(je7 je7Var, Context context) {
        this.d = je7Var;
        this.c = context;
    }

    @Override
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 0) {
            return ((fr6) ci9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.U;
    }

    @Override
    public final int d(int i) {
        je7 je7Var = this.d;
        if (je7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != je7Var.L && i != je7Var.S) {
            if (i == je7Var.O) {
                return 3;
            }
            if (i == je7Var.P) {
                return 4;
            }
            if (i == je7Var.R) {
                return 5;
            }
            if (i == je7Var.T) {
                return 6;
            }
            if (i == je7Var.Q) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.ci9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he7.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        je7 je7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new th6(context, nm.M(40.0f), nm.M(120.0f));
                                }
                            } else {
                                view = new z54(context, 16);
                                view.setLayoutParams(new oh9(-1, 16));
                            }
                        } else {
                            view = new ie7(je7Var, context);
                            view.setLayoutParams(new oh9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    mh0 mh0Var = new mh0(je7Var.getResourceProvider());
                    je7Var.g0 = mh0Var;
                    view = new ge7(this, this.c, i2, mh0Var, je7Var.getResourceProvider());
                } else {
                    bm5 bm5Var = new bm5(this.c, yle.A6, 16, 11, false, je7Var.getResourceProvider());
                    bm5Var.setHeight(43);
                    view = bm5Var;
                }
            } else {
                je7Var.getResourceProvider();
                view = new tma(context, (y69) null);
            }
        } else {
            fr6 fr6Var = new fr6(6, 2, je7Var.getResourceProvider(), this.c, false);
            fr6Var.setDividerColor(yle.X6);
            view = fr6Var;
        }
        return new ci9(view);
    }
}
