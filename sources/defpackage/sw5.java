package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class sw5 extends lc9 {
    public final xw5 c;

    public sw5(xw5 xw5Var) {
        this.c = xw5Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        xw5 xw5Var = this.c;
        if (b == xw5Var.n1) {
            if (xw5Var.h1.admin_id != ygc.h(xw5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < xw5Var.s1 || b >= xw5Var.t1) {
            if (b >= xw5Var.E1 && b < xw5Var.F1) {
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
        xw5 xw5Var = this.c;
        if (i != xw5Var.m1 && i != xw5Var.D1 && i != xw5Var.r1 && i != xw5Var.k1) {
            if (i != xw5Var.n1) {
                if (i < xw5Var.E1 || i >= xw5Var.F1) {
                    if (i < xw5Var.s1 || i >= xw5Var.t1) {
                        if (i != xw5Var.o1 && i != xw5Var.p1) {
                            if (i == xw5Var.x1) {
                                return 3;
                            }
                            if (i == xw5Var.y1) {
                                return 4;
                            }
                            if (i == xw5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != xw5Var.A1 && i != xw5Var.B1) {
                                if (i == xw5Var.q1) {
                                    return 7;
                                }
                                if (i == xw5Var.C1) {
                                    return 8;
                                }
                                if (i == xw5Var.l1) {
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
    public final void t(defpackage.pd9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw5.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ln4 ln4Var;
        nw5 nw5Var;
        Context context = viewGroup.getContext();
        xw5 xw5Var = this.c;
        switch (i) {
            case 1:
                nw5Var = new vw5(context);
                break;
            case 2:
                int i2 = xtb.a7;
                View fiaVar = new fia(context, xtb.w0(null, i2, false), 0);
                vub.h(i2, null, fiaVar);
                nw5Var = fiaVar;
                break;
            case 3:
                nw5 nw5Var2 = new nw5(this, context, xw5Var.K1, xw5Var, xw5Var.X1);
                nw5Var2.setDelegate(new rw5(this));
                nw5Var2.setLayoutParams(new bd9(-1, -2));
                nw5Var = nw5Var2;
                break;
            case 4:
                nw5Var = new ww5(xw5Var, context);
                break;
            case 5:
                ln4 ln4Var2 = new ln4(context, null);
                ln4Var2.setIsSingleCell(true);
                ln4Var2.setViewType(10);
                ln4Var2.x = false;
                ln4Var2.setPaddingLeft(ol.M(10.0f));
                ln4Var = ln4Var2;
                nw5Var = ln4Var;
                break;
            case 6:
                ln4Var = new h82(context, (byte) 10);
                nw5Var = ln4Var;
                break;
            case 7:
                nw5Var = new fia(context, (dn9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                vub.X(textView, xtb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, tye.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                nw5Var = frameLayout;
                break;
            case 9:
                nw5Var = new uw5(xw5Var, context);
                break;
            default:
                nw5Var = new h95(context, xw5Var.H0);
                break;
        }
        return ny6.h(nw5Var, nw5Var, -1, -2);
    }
}
