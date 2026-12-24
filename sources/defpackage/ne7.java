package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class ne7 extends ai9 {
    public final Context c;
    public final pe7 d;

    public ne7(pe7 pe7Var, Context context) {
        this.d = pe7Var;
        this.c = context;
    }

    @Override
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 0) {
            return ((xq6) cj9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        pe7 pe7Var = this.d;
        if (pe7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != pe7Var.I && i != pe7Var.P) {
            if (i == pe7Var.L) {
                return 3;
            }
            if (i == pe7Var.M) {
                return 4;
            }
            if (i == pe7Var.O) {
                return 5;
            }
            if (i == pe7Var.Q) {
                return 6;
            }
            if (i == pe7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.cj9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne7.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        pe7 pe7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new bi6(context, bm.M(40.0f), bm.M(120.0f));
                                }
                            } else {
                                view = new s54(context, 16);
                                view.setLayoutParams(new oi9(-1, 16));
                            }
                        } else {
                            view = new oe7(pe7Var, context);
                            view.setLayoutParams(new oi9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    wg0 wg0Var = new wg0(pe7Var.getResourceProvider());
                    pe7Var.d0 = wg0Var;
                    view = new me7(this, this.c, i2, wg0Var, pe7Var.getResourceProvider());
                } else {
                    jm5 jm5Var = new jm5(this.c, p0c.A6, 16, 11, false, pe7Var.getResourceProvider());
                    jm5Var.setHeight(43);
                    view = jm5Var;
                }
            } else {
                pe7Var.getResourceProvider();
                view = new aoa(context, (nu9) null);
            }
        } else {
            xq6 xq6Var = new xq6(6, 2, pe7Var.getResourceProvider(), this.c, false);
            xq6Var.setDividerColor(p0c.X6);
            view = xq6Var;
        }
        return new cj9(view);
    }
}
