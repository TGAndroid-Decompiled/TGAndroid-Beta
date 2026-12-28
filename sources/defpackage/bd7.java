package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class bd7 extends jf9 {
    public final Context c;
    public final dd7 d;

    public bd7(dd7 dd7Var, Context context) {
        this.d = dd7Var;
        this.c = context;
    }

    @Override
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof kq6) {
            ((kq6) view).a();
        }
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 0) {
            return ((kq6) kg9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.U;
    }

    @Override
    public final int d(int i) {
        dd7 dd7Var = this.d;
        if (dd7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != dd7Var.L && i != dd7Var.S) {
            if (i == dd7Var.O) {
                return 3;
            }
            if (i == dd7Var.P) {
                return 4;
            }
            if (i == dd7Var.R) {
                return 5;
            }
            if (i == dd7Var.T) {
                return 6;
            }
            if (i == dd7Var.Q) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.kg9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd7.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        dd7 dd7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new ph6(context, nm.M(40.0f), nm.M(120.0f));
                                }
                            } else {
                                view = new y54(context, 16);
                                view.setLayoutParams(new wf9(-1, 16));
                            }
                        } else {
                            view = new cd7(dd7Var, context);
                            view.setLayoutParams(new wf9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    mh0 mh0Var = new mh0(dd7Var.getResourceProvider());
                    dd7Var.g0 = mh0Var;
                    view = new ad7(this, this.c, i2, mh0Var, dd7Var.getResourceProvider());
                } else {
                    zl5 zl5Var = new zl5(this.c, aje.A6, 16, 11, false, dd7Var.getResourceProvider());
                    zl5Var.setHeight(43);
                    view = zl5Var;
                }
            } else {
                dd7Var.getResourceProvider();
                view = new yka(context, (g59) null);
            }
        } else {
            kq6 kq6Var = new kq6(6, 2, dd7Var.getResourceProvider(), this.c, false);
            kq6Var.setDividerColor(aje.X6);
            view = kq6Var;
        }
        return new kg9(view);
    }
}
