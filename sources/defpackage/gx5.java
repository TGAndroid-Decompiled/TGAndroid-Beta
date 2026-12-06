package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class gx5 extends be9 {
    public final lx5 c;

    public gx5(lx5 lx5Var) {
        this.c = lx5Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int b = ef9Var.b();
        lx5 lx5Var = this.c;
        if (b == lx5Var.n1) {
            if (lx5Var.h1.admin_id != uic.h(lx5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < lx5Var.s1 || b >= lx5Var.t1) {
            if (b >= lx5Var.E1 && b < lx5Var.F1) {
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
        lx5 lx5Var = this.c;
        if (i != lx5Var.m1 && i != lx5Var.D1 && i != lx5Var.r1 && i != lx5Var.k1) {
            if (i != lx5Var.n1) {
                if (i < lx5Var.E1 || i >= lx5Var.F1) {
                    if (i < lx5Var.s1 || i >= lx5Var.t1) {
                        if (i != lx5Var.o1 && i != lx5Var.p1) {
                            if (i == lx5Var.x1) {
                                return 3;
                            }
                            if (i == lx5Var.y1) {
                                return 4;
                            }
                            if (i == lx5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != lx5Var.A1 && i != lx5Var.B1) {
                                if (i == lx5Var.q1) {
                                    return 7;
                                }
                                if (i == lx5Var.C1) {
                                    return 8;
                                }
                                if (i == lx5Var.l1) {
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
    public final void t(defpackage.ef9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx5.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        wn4 wn4Var;
        bx5 bx5Var;
        Context context = viewGroup.getContext();
        lx5 lx5Var = this.c;
        switch (i) {
            case 1:
                bx5Var = new jx5(context);
                break;
            case 2:
                int i2 = svb.a7;
                View xjaVar = new xja(context, svb.x0(null, i2, false), 0);
                qwb.h(i2, null, xjaVar);
                bx5Var = xjaVar;
                break;
            case 3:
                bx5 bx5Var2 = new bx5(this, context, lx5Var.K1, lx5Var, lx5Var.X1);
                bx5Var2.setDelegate(new fx5(this));
                bx5Var2.setLayoutParams(new qe9(-1, -2));
                bx5Var = bx5Var2;
                break;
            case 4:
                bx5Var = new kx5(lx5Var, context);
                break;
            case 5:
                wn4 wn4Var2 = new wn4(context, null);
                wn4Var2.setIsSingleCell(true);
                wn4Var2.setViewType(10);
                wn4Var2.x = false;
                wn4Var2.setPaddingLeft(ul.M(10.0f));
                wn4Var = wn4Var2;
                bx5Var = wn4Var;
                break;
            case 6:
                wn4Var = new m82(context, (byte) 10);
                bx5Var = wn4Var;
                break;
            case 7:
                bx5Var = new xja(context, (to9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                qwb.X(textView, svb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, n0f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                bx5Var = frameLayout;
                break;
            case 9:
                bx5Var = new ix5(lx5Var, context);
                break;
            default:
                bx5Var = new w95(context, lx5Var.H0);
                break;
        }
        return ez6.h(bx5Var, bx5Var, -1, -2);
    }
}
