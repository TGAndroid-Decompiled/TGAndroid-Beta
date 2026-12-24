package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class ok7 extends to9 {
    public final Context c;
    public final qk7 d;

    public ok7(qk7 qk7Var, Context context) {
        this.d = qk7Var;
        this.c = context;
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
            return ((yw6) vp9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.U;
    }

    @Override
    public final int d(int i) {
        qk7 qk7Var = this.d;
        if (qk7Var.V.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != qk7Var.L && i != qk7Var.S) {
            if (i == qk7Var.O) {
                return 3;
            }
            if (i == qk7Var.P) {
                return 4;
            }
            if (i == qk7Var.R) {
                return 5;
            }
            if (i == qk7Var.T) {
                return 6;
            }
            if (i == qk7Var.Q) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.vp9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok7.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        qk7 qk7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new co6(context, cn.M(40.0f), cn.M(120.0f));
                                }
                            } else {
                                view = new u94(context, 16);
                                view.setLayoutParams(new hp9(-1, 16));
                            }
                        } else {
                            view = new pk7(qk7Var, context);
                            view.setLayoutParams(new hp9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    ii0 ii0Var = new ii0(qk7Var.getResourceProvider());
                    qk7Var.g0 = ii0Var;
                    view = new nk7(this, this.c, i2, ii0Var, qk7Var.getResourceProvider());
                } else {
                    xr5 xr5Var = new xr5(this.c, l8c.A6, 16, 11, false, qk7Var.getResourceProvider());
                    xr5Var.setHeight(43);
                    view = xr5Var;
                }
            } else {
                qk7Var.getResourceProvider();
                view = new qva(context, (dg9) null);
            }
        } else {
            yw6 yw6Var = new yw6(6, 2, qk7Var.getResourceProvider(), this.c, false);
            yw6Var.setDividerColor(l8c.X6);
            view = yw6Var;
        }
        return new vp9(view);
    }
}
