package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class lc7 extends xe9 {
    public final Context c;
    public final nc7 d;

    public lc7(nc7 nc7Var, Context context) {
        this.d = nc7Var;
        this.c = context;
    }

    @Override
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 0) {
            return ((ip6) zf9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        nc7 nc7Var = this.d;
        if (nc7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != nc7Var.I && i != nc7Var.P) {
            if (i == nc7Var.L) {
                return 3;
            }
            if (i == nc7Var.M) {
                return 4;
            }
            if (i == nc7Var.O) {
                return 5;
            }
            if (i == nc7Var.Q) {
                return 6;
            }
            if (i == nc7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.zf9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lc7.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        nc7 nc7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new og6(context, am.M(40.0f), am.M(120.0f));
                                }
                            } else {
                                view = new d54(context, 16);
                                view.setLayoutParams(new lf9(-1, 16));
                            }
                        } else {
                            view = new mc7(nc7Var, context);
                            view.setLayoutParams(new lf9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    wg0 wg0Var = new wg0(nc7Var.getResourceProvider());
                    nc7Var.d0 = wg0Var;
                    view = new kc7(this, this.c, i2, wg0Var, nc7Var.getResourceProvider());
                } else {
                    yk5 yk5Var = new yk5(this.c, jwb.G6, 16, 11, false, nc7Var.getResourceProvider());
                    yk5Var.setHeight(43);
                    view = yk5Var;
                }
            } else {
                nc7Var.getResourceProvider();
                view = new mka(context, (gp9) null);
            }
        } else {
            ip6 ip6Var = new ip6(this.c, 6, 2, false, nc7Var.getResourceProvider());
            ip6Var.setDividerColor(jwb.d7);
            view = ip6Var;
        }
        return new zf9(view);
    }
}
