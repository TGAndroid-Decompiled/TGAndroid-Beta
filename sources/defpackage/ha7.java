package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class ha7 extends sb9 {
    public final Context c;
    public final ja7 d;

    public ha7(ja7 ja7Var, Context context) {
        this.d = ja7Var;
        this.c = context;
    }

    @Override
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 0) {
            return ((sm6) yc9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        ja7 ja7Var = this.d;
        if (ja7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != ja7Var.I && i != ja7Var.P) {
            if (i == ja7Var.L) {
                return 3;
            }
            if (i == ja7Var.M) {
                return 4;
            }
            if (i == ja7Var.O) {
                return 5;
            }
            if (i == ja7Var.Q) {
                return 6;
            }
            if (i == ja7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.yc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha7.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        ja7 ja7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new ae6(context, gl.M(40.0f), gl.M(120.0f));
                                }
                            } else {
                                view = new c44(context, 16);
                                view.setLayoutParams(new kc9(-1, 16));
                            }
                        } else {
                            view = new ia7(ja7Var, context);
                            view.setLayoutParams(new kc9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    yf0 yf0Var = new yf0(ja7Var.getResourceProvider());
                    ja7Var.d0 = yf0Var;
                    view = new ga7(this, this.c, i2, yf0Var, ja7Var.getResourceProvider());
                } else {
                    mi5 mi5Var = new mi5(this.c, ctb.G6, 16, 11, false, ja7Var.getResourceProvider());
                    mi5Var.setHeight(43);
                    view = mi5Var;
                }
            } else {
                ja7Var.getResourceProvider();
                view = new oha(context, (mm9) null);
            }
        } else {
            sm6 sm6Var = new sm6(this.c, 6, 2, false, ja7Var.getResourceProvider());
            sm6Var.setDividerColor(ctb.d7);
            view = sm6Var;
        }
        return new yc9(view);
    }
}
