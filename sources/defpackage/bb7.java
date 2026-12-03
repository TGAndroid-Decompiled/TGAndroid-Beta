package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public final class bb7 extends lc9 {
    public final Context c;
    public final db7 d;

    public bb7(db7 db7Var, Context context) {
        this.d = db7Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
            return ((mn6) pd9Var.a).getCurrentObject() instanceof TLObject;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.R;
    }

    @Override
    public final int d(int i) {
        db7 db7Var = this.d;
        if (db7Var.S.contains(Integer.valueOf(i))) {
            return 1;
        }
        if (i != db7Var.I && i != db7Var.P) {
            if (i == db7Var.L) {
                return 3;
            }
            if (i == db7Var.M) {
                return 4;
            }
            if (i == db7Var.O) {
                return 5;
            }
            if (i == db7Var.Q) {
                return 6;
            }
            if (i == db7Var.N) {
                return 7;
            }
            return 0;
        }
        return 2;
    }

    @Override
    public final void t(defpackage.pd9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb7.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        int i2;
        db7 db7Var = this.d;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    view = new ve6(context, pl.M(40.0f), pl.M(120.0f));
                                }
                            } else {
                                view = new x44(context, 16);
                                view.setLayoutParams(new bd9(-1, 16));
                            }
                        } else {
                            view = new cb7(db7Var, context);
                            view.setLayoutParams(new bd9(-1, -2));
                        }
                    }
                    if (i == 4) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    mg0 mg0Var = new mg0(db7Var.getResourceProvider());
                    db7Var.d0 = mg0Var;
                    view = new ab7(this, this.c, i2, mg0Var, db7Var.getResourceProvider());
                } else {
                    hj5 hj5Var = new hj5(this.c, wtb.G6, 16, 11, false, db7Var.getResourceProvider());
                    hj5Var.setHeight(43);
                    view = hj5Var;
                }
            } else {
                db7Var.getResourceProvider();
                view = new fia(context, (ep9) null);
            }
        } else {
            mn6 mn6Var = new mn6(this.c, 6, 2, false, db7Var.getResourceProvider());
            mn6Var.setDividerColor(wtb.d7);
            view = mn6Var;
        }
        return new pd9(view);
    }
}
