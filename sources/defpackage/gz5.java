package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class gz5 extends cg9 {
    public final lz5 c;

    public gz5(lz5 lz5Var) {
        this.c = lz5Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int b = eh9Var.b();
        lz5 lz5Var = this.c;
        if (b == lz5Var.n1) {
            if (lz5Var.h1.admin_id != dlc.h(lz5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < lz5Var.s1 || b >= lz5Var.t1) {
            if (b >= lz5Var.E1 && b < lz5Var.F1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.I1;
    }

    @Override
    public final int d(int i) {
        lz5 lz5Var = this.c;
        if (i != lz5Var.m1 && i != lz5Var.D1 && i != lz5Var.r1 && i != lz5Var.k1) {
            if (i != lz5Var.n1) {
                if (i < lz5Var.E1 || i >= lz5Var.F1) {
                    if (i < lz5Var.s1 || i >= lz5Var.t1) {
                        if (i != lz5Var.o1 && i != lz5Var.p1) {
                            if (i == lz5Var.x1) {
                                return 3;
                            }
                            if (i == lz5Var.y1) {
                                return 4;
                            }
                            if (i == lz5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != lz5Var.A1 && i != lz5Var.B1) {
                                if (i == lz5Var.q1) {
                                    return 7;
                                }
                                if (i == lz5Var.C1) {
                                    return 8;
                                }
                                if (i == lz5Var.l1) {
                                    return 9;
                                }
                                return 0;
                            }
                            return 6;
                        }
                        return 2;
                    }
                    return 1;
                }
                return 1;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.eh9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz5.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        qo4 qo4Var;
        cz5 cz5Var;
        Context context = viewGroup.getContext();
        lz5 lz5Var = this.c;
        switch (i) {
            case 1:
                cz5Var = new jz5(context);
                break;
            case 2:
                int i2 = cyb.U6;
                View zlaVar = new zla(context, cyb.v0(null, i2, false), 0);
                ezb.h(i2, null, zlaVar);
                cz5Var = zlaVar;
                break;
            case 3:
                cz5 cz5Var2 = new cz5(this, context, lz5Var.K1, lz5Var, lz5Var.X1);
                cz5Var2.setDelegate(new fz5(this));
                cz5Var2.setLayoutParams(new qg9(-1, -2));
                cz5Var = cz5Var2;
                break;
            case 4:
                cz5Var = new kz5(lz5Var, context);
                break;
            case 5:
                qo4 qo4Var2 = new qo4(context, null);
                qo4Var2.setIsSingleCell(true);
                qo4Var2.setViewType(10);
                qo4Var2.x = false;
                qo4Var2.setPaddingLeft(bm.M(10.0f));
                qo4Var = qo4Var2;
                cz5Var = qo4Var;
                break;
            case 6:
                qo4Var = new n82(context, (byte) 10);
                cz5Var = qo4Var;
                break;
            case 7:
                cz5Var = new zla(context, (ps9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                ezb.X(textView, cyb.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, h3f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                cz5Var = frameLayout;
                break;
            case 9:
                cz5Var = new iz5(lz5Var, context);
                break;
            default:
                cz5Var = new ub5(context, lz5Var.H0);
                break;
        }
        return d37.h(cz5Var, cz5Var, -1, -2);
    }
}
