package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class iy5 extends xe9 {
    public final ny5 c;

    public iy5(ny5 ny5Var) {
        this.c = ny5Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int b = zf9Var.b();
        ny5 ny5Var = this.c;
        if (b == ny5Var.n1) {
            if (ny5Var.h1.admin_id != djc.h(ny5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < ny5Var.s1 || b >= ny5Var.t1) {
            if (b >= ny5Var.E1 && b < ny5Var.F1) {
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
        ny5 ny5Var = this.c;
        if (i != ny5Var.m1 && i != ny5Var.D1 && i != ny5Var.r1 && i != ny5Var.k1) {
            if (i != ny5Var.n1) {
                if (i < ny5Var.E1 || i >= ny5Var.F1) {
                    if (i < ny5Var.s1 || i >= ny5Var.t1) {
                        if (i != ny5Var.o1 && i != ny5Var.p1) {
                            if (i == ny5Var.x1) {
                                return 3;
                            }
                            if (i == ny5Var.y1) {
                                return 4;
                            }
                            if (i == ny5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != ny5Var.A1 && i != ny5Var.B1) {
                                if (i == ny5Var.q1) {
                                    return 7;
                                }
                                if (i == ny5Var.C1) {
                                    return 8;
                                }
                                if (i == ny5Var.l1) {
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
    public final void t(defpackage.zf9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy5.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ao4 ao4Var;
        ey5 ey5Var;
        Context context = viewGroup.getContext();
        ny5 ny5Var = this.c;
        switch (i) {
            case 1:
                ey5Var = new ly5(context);
                break;
            case 2:
                int i2 = jwb.a7;
                View mkaVar = new mka(context, jwb.x0(null, i2, false), 0);
                hxb.h(i2, null, mkaVar);
                ey5Var = mkaVar;
                break;
            case 3:
                ey5 ey5Var2 = new ey5(this, context, ny5Var.K1, ny5Var, ny5Var.X1);
                ey5Var2.setDelegate(new hy5(this));
                ey5Var2.setLayoutParams(new lf9(-1, -2));
                ey5Var = ey5Var2;
                break;
            case 4:
                ey5Var = new my5(ny5Var, context);
                break;
            case 5:
                ao4 ao4Var2 = new ao4(context, null);
                ao4Var2.setIsSingleCell(true);
                ao4Var2.setViewType(10);
                ao4Var2.x = false;
                ao4Var2.setPaddingLeft(am.M(10.0f));
                ao4Var = ao4Var2;
                ey5Var = ao4Var;
                break;
            case 6:
                ao4Var = new n82(context, (byte) 10);
                ey5Var = ao4Var;
                break;
            case 7:
                ey5Var = new mka(context, (gp9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                hxb.X(textView, jwb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, b1f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                ey5Var = frameLayout;
                break;
            case 9:
                ey5Var = new ky5(ny5Var, context);
                break;
            default:
                ey5Var = new ab5(context, ny5Var.H0);
                break;
        }
        return xz6.h(ey5Var, ey5Var, -1, -2);
    }
}
