package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class tw5 extends lc9 {
    public final yw5 c;

    public tw5(yw5 yw5Var) {
        this.c = yw5Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        yw5 yw5Var = this.c;
        if (b == yw5Var.n1) {
            if (yw5Var.h1.admin_id != ygc.h(yw5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < yw5Var.s1 || b >= yw5Var.t1) {
            if (b >= yw5Var.E1 && b < yw5Var.F1) {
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
        yw5 yw5Var = this.c;
        if (i != yw5Var.m1 && i != yw5Var.D1 && i != yw5Var.r1 && i != yw5Var.k1) {
            if (i != yw5Var.n1) {
                if (i < yw5Var.E1 || i >= yw5Var.F1) {
                    if (i < yw5Var.s1 || i >= yw5Var.t1) {
                        if (i != yw5Var.o1 && i != yw5Var.p1) {
                            if (i == yw5Var.x1) {
                                return 3;
                            }
                            if (i == yw5Var.y1) {
                                return 4;
                            }
                            if (i == yw5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != yw5Var.A1 && i != yw5Var.B1) {
                                if (i == yw5Var.q1) {
                                    return 7;
                                }
                                if (i == yw5Var.C1) {
                                    return 8;
                                }
                                if (i == yw5Var.l1) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw5.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        mn4 mn4Var;
        ow5 ow5Var;
        Context context = viewGroup.getContext();
        yw5 yw5Var = this.c;
        switch (i) {
            case 1:
                ow5Var = new ww5(context);
                break;
            case 2:
                int i2 = wtb.a7;
                View fiaVar = new fia(context, wtb.w0(null, i2, false), 0);
                uub.h(i2, null, fiaVar);
                ow5Var = fiaVar;
                break;
            case 3:
                ow5 ow5Var2 = new ow5(this, context, yw5Var.K1, yw5Var, yw5Var.X1);
                ow5Var2.setDelegate(new sw5(this));
                ow5Var2.setLayoutParams(new bd9(-1, -2));
                ow5Var = ow5Var2;
                break;
            case 4:
                ow5Var = new xw5(yw5Var, context);
                break;
            case 5:
                mn4 mn4Var2 = new mn4(context, null);
                mn4Var2.setIsSingleCell(true);
                mn4Var2.setViewType(10);
                mn4Var2.x = false;
                mn4Var2.setPaddingLeft(pl.M(10.0f));
                mn4Var = mn4Var2;
                ow5Var = mn4Var;
                break;
            case 6:
                mn4Var = new i82(context, (byte) 10);
                ow5Var = mn4Var;
                break;
            case 7:
                ow5Var = new fia(context, (ep9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                uub.X(textView, wtb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, sye.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                ow5Var = frameLayout;
                break;
            case 9:
                ow5Var = new vw5(yw5Var, context);
                break;
            default:
                ow5Var = new i95(context, yw5Var.H0);
                break;
        }
        return x07.h(ow5Var, ow5Var, -1, -2);
    }
}
