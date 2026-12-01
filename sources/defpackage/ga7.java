package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class ga7 extends pb9 {
    public final Context c;
    public final ia7 d;

    public ga7(ia7 ia7Var, Context context) {
        this.d = ia7Var;
        this.c = context;
    }

    @Override
    public final void A(vc9 vc9Var) {
        View view = vc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 0) {
            return ((rm6) vc9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        ia7 ia7Var = this.d;
        if (ia7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != ia7Var.I && i != ia7Var.P) {
            if (i == ia7Var.L) {
                return 3;
            }
            if (i == ia7Var.M) {
                return 4;
            }
            if (i == ia7Var.O) {
                return 5;
            }
            if (i == ia7Var.Q) {
                return 6;
            }
            if (i == ia7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.vc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga7.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        ia7 ia7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new zd6(context, gl.M(40.0f), gl.M(120.0f));
                                }
                            } else {
                                view = new b44(context, 16);
                                view.setLayoutParams(new hc9(-1, 16));
                            }
                        } else {
                            view = new ha7(ia7Var, context);
                            view.setLayoutParams(new hc9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    yf0 yf0Var = new yf0(ia7Var.getResourceProvider());
                    ia7Var.d0 = yf0Var;
                    view = new fa7(this, this.c, i2, yf0Var, ia7Var.getResourceProvider());
                } else {
                    li5 li5Var = new li5(this.c, zsb.G6, 16, 11, false, ia7Var.getResourceProvider());
                    li5Var.setHeight(43);
                    view = li5Var;
                }
            } else {
                ia7Var.getResourceProvider();
                view = new lha(context, (jm9) null);
            }
        } else {
            rm6 rm6Var = new rm6(this.c, 6, 2, false, ia7Var.getResourceProvider());
            rm6Var.setDividerColor(zsb.d7);
            view = rm6Var;
        }
        return new vc9(view);
    }
}
