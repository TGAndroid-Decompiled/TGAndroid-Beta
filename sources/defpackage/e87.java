package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class e87 extends k99 {
    public final Context c;
    public final g87 d;

    public e87(g87 g87Var, Context context) {
        this.d = g87Var;
        this.c = context;
    }

    @Override
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 0) {
            return ((qk6) na9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        g87 g87Var = this.d;
        if (g87Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != g87Var.I && i != g87Var.P) {
            if (i == g87Var.L) {
                return 3;
            }
            if (i == g87Var.M) {
                return 4;
            }
            if (i == g87Var.O) {
                return 5;
            }
            if (i == g87Var.Q) {
                return 6;
            }
            if (i == g87Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.na9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e87.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        g87 g87Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new yb6(context, gl.M(40.0f), gl.M(120.0f));
                                }
                            } else {
                                view = new c34(context, 16);
                                view.setLayoutParams(new z99(-1, 16));
                            }
                        } else {
                            view = new f87(g87Var, context);
                            view.setLayoutParams(new z99(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    of0 of0Var = new of0(g87Var.getResourceProvider());
                    g87Var.d0 = of0Var;
                    view = new d87(this, this.c, i2, of0Var, g87Var.getResourceProvider());
                } else {
                    kg5 kg5Var = new kg5(this.c, pqb.G6, 16, 11, false, g87Var.getResourceProvider());
                    kg5Var.setHeight(43);
                    view = kg5Var;
                }
            } else {
                g87Var.getResourceProvider();
                view = new efa(context, (ck9) null);
            }
        } else {
            qk6 qk6Var = new qk6(this.c, 6, 2, false, g87Var.getResourceProvider());
            qk6Var.setDividerColor(pqb.d7);
            view = qk6Var;
        }
        return new na9(view);
    }
}
