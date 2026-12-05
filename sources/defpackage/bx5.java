package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class bx5 extends sd9 {
    public final gx5 c;

    public bx5(gx5 gx5Var) {
        this.c = gx5Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int b = ue9Var.b();
        gx5 gx5Var = this.c;
        if (b == gx5Var.n1) {
            if (gx5Var.h1.admin_id != nic.h(gx5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < gx5Var.s1 || b >= gx5Var.t1) {
            if (b >= gx5Var.E1 && b < gx5Var.F1) {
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
        gx5 gx5Var = this.c;
        if (i != gx5Var.m1 && i != gx5Var.D1 && i != gx5Var.r1 && i != gx5Var.k1) {
            if (i != gx5Var.n1) {
                if (i < gx5Var.E1 || i >= gx5Var.F1) {
                    if (i < gx5Var.s1 || i >= gx5Var.t1) {
                        if (i != gx5Var.o1 && i != gx5Var.p1) {
                            if (i == gx5Var.x1) {
                                return 3;
                            }
                            if (i == gx5Var.y1) {
                                return 4;
                            }
                            if (i == gx5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != gx5Var.A1 && i != gx5Var.B1) {
                                if (i == gx5Var.q1) {
                                    return 7;
                                }
                                if (i == gx5Var.C1) {
                                    return 8;
                                }
                                if (i == gx5Var.l1) {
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
    public final void t(defpackage.ue9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx5.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        vn4 vn4Var;
        ww5 ww5Var;
        Context context = viewGroup.getContext();
        gx5 gx5Var = this.c;
        switch (i) {
            case 1:
                ww5Var = new ex5(context);
                break;
            case 2:
                int i2 = lvb.a7;
                View mjaVar = new mja(context, lvb.w0(null, i2, false), 0);
                jwb.h(i2, null, mjaVar);
                ww5Var = mjaVar;
                break;
            case 3:
                ww5 ww5Var2 = new ww5(this, context, gx5Var.K1, gx5Var, gx5Var.X1);
                ww5Var2.setDelegate(new ax5(this));
                ww5Var2.setLayoutParams(new ge9(-1, -2));
                ww5Var = ww5Var2;
                break;
            case 4:
                ww5Var = new fx5(gx5Var, context);
                break;
            case 5:
                vn4 vn4Var2 = new vn4(context, null);
                vn4Var2.setIsSingleCell(true);
                vn4Var2.setViewType(10);
                vn4Var2.x = false;
                vn4Var2.setPaddingLeft(pl.M(10.0f));
                vn4Var = vn4Var2;
                ww5Var = vn4Var;
                break;
            case 6:
                vn4Var = new h82(context, (byte) 10);
                ww5Var = vn4Var;
                break;
            case 7:
                ww5Var = new mja(context, (io9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                jwb.X(textView, lvb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, j0f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                ww5Var = frameLayout;
                break;
            case 9:
                ww5Var = new dx5(gx5Var, context);
                break;
            default:
                ww5Var = new q95(context, gx5Var.H0);
                break;
        }
        return wx6.h(ww5Var, ww5Var, -1, -2);
    }
}
