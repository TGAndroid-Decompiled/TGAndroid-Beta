package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class gd7 extends zf9 {
    public final Context c;
    public final id7 d;

    public gd7(id7 id7Var, Context context) {
        this.d = id7Var;
        this.c = context;
    }

    @Override
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 0) {
            return ((cq6) bh9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        id7 id7Var = this.d;
        if (id7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != id7Var.I && i != id7Var.P) {
            if (i == id7Var.L) {
                return 3;
            }
            if (i == id7Var.M) {
                return 4;
            }
            if (i == id7Var.O) {
                return 5;
            }
            if (i == id7Var.Q) {
                return 6;
            }
            if (i == id7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.bh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd7.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        id7 id7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new kh6(context, bm.M(40.0f), bm.M(120.0f));
                                }
                            } else {
                                view = new r54(context, 16);
                                view.setLayoutParams(new ng9(-1, 16));
                            }
                        } else {
                            view = new hd7(id7Var, context);
                            view.setLayoutParams(new ng9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    wg0 wg0Var = new wg0(id7Var.getResourceProvider());
                    id7Var.d0 = wg0Var;
                    view = new fd7(this, this.c, i2, wg0Var, id7Var.getResourceProvider());
                } else {
                    tl5 tl5Var = new tl5(this.c, vxb.A6, 16, 11, false, id7Var.getResourceProvider());
                    tl5Var.setHeight(43);
                    view = tl5Var;
                }
            } else {
                id7Var.getResourceProvider();
                view = new wla(context, (ms9) null);
            }
        } else {
            cq6 cq6Var = new cq6(this.c, 6, 2, false, id7Var.getResourceProvider());
            cq6Var.setDividerColor(vxb.X6);
            view = cq6Var;
        }
        return new bh9(view);
    }
}
