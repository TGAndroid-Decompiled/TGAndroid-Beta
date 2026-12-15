package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class kd7 extends dg9 {
    public final Context c;
    public final md7 d;

    public kd7(md7 md7Var, Context context) {
        this.d = md7Var;
        this.c = context;
    }

    @Override
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 0) {
            return ((fq6) fh9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        md7 md7Var = this.d;
        if (md7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != md7Var.I && i != md7Var.P) {
            if (i == md7Var.L) {
                return 3;
            }
            if (i == md7Var.M) {
                return 4;
            }
            if (i == md7Var.O) {
                return 5;
            }
            if (i == md7Var.Q) {
                return 6;
            }
            if (i == md7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.fh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd7.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        md7 md7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new nh6(context, bm.M(40.0f), bm.M(120.0f));
                                }
                            } else {
                                view = new u54(context, 16);
                                view.setLayoutParams(new rg9(-1, 16));
                            }
                        } else {
                            view = new ld7(md7Var, context);
                            view.setLayoutParams(new rg9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    wg0 wg0Var = new wg0(md7Var.getResourceProvider());
                    md7Var.d0 = wg0Var;
                    view = new jd7(this, this.c, i2, wg0Var, md7Var.getResourceProvider());
                } else {
                    wl5 wl5Var = new wl5(this.c, eyb.A6, 16, 11, false, md7Var.getResourceProvider());
                    wl5Var.setHeight(43);
                    view = wl5Var;
                }
            } else {
                md7Var.getResourceProvider();
                view = new ama(context, (qs9) null);
            }
        } else {
            fq6 fq6Var = new fq6(this.c, 6, 2, false, md7Var.getResourceProvider());
            fq6Var.setDividerColor(eyb.X6);
            view = fq6Var;
        }
        return new fh9(view);
    }
}
