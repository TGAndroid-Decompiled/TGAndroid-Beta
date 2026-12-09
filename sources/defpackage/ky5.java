package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ky5 extends gf9 {
    public final py5 c;

    public ky5(py5 py5Var) {
        this.c = py5Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int b = ig9Var.b();
        py5 py5Var = this.c;
        if (b == py5Var.n1) {
            if (py5Var.h1.admin_id != njc.h(py5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < py5Var.s1 || b >= py5Var.t1) {
            if (b >= py5Var.E1 && b < py5Var.F1) {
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
        py5 py5Var = this.c;
        if (i != py5Var.m1 && i != py5Var.D1 && i != py5Var.r1 && i != py5Var.k1) {
            if (i != py5Var.n1) {
                if (i < py5Var.E1 || i >= py5Var.F1) {
                    if (i < py5Var.s1 || i >= py5Var.t1) {
                        if (i != py5Var.o1 && i != py5Var.p1) {
                            if (i == py5Var.x1) {
                                return 3;
                            }
                            if (i == py5Var.y1) {
                                return 4;
                            }
                            if (i == py5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != py5Var.A1 && i != py5Var.B1) {
                                if (i == py5Var.q1) {
                                    return 7;
                                }
                                if (i == py5Var.C1) {
                                    return 8;
                                }
                                if (i == py5Var.l1) {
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
    public final void t(defpackage.ig9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky5.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        bo4 bo4Var;
        gy5 gy5Var;
        Context context = viewGroup.getContext();
        py5 py5Var = this.c;
        switch (i) {
            case 1:
                gy5Var = new ny5(context);
                break;
            case 2:
                int i2 = nwb.a7;
                View skaVar = new ska(context, nwb.x0(null, i2, false), 0);
                lxb.h(i2, null, skaVar);
                gy5Var = skaVar;
                break;
            case 3:
                gy5 gy5Var2 = new gy5(this, context, py5Var.K1, py5Var, py5Var.X1);
                gy5Var2.setDelegate(new jy5(this));
                gy5Var2.setLayoutParams(new uf9(-1, -2));
                gy5Var = gy5Var2;
                break;
            case 4:
                gy5Var = new oy5(py5Var, context);
                break;
            case 5:
                bo4 bo4Var2 = new bo4(context, null);
                bo4Var2.setIsSingleCell(true);
                bo4Var2.setViewType(10);
                bo4Var2.x = false;
                bo4Var2.setPaddingLeft(bm.M(10.0f));
                bo4Var = bo4Var2;
                gy5Var = bo4Var;
                break;
            case 6:
                bo4Var = new q82(context, (byte) 10);
                gy5Var = bo4Var;
                break;
            case 7:
                gy5Var = new ska(context, (op9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                lxb.X(textView, nwb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, k1f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                gy5Var = frameLayout;
                break;
            case 9:
                gy5Var = new my5(py5Var, context);
                break;
            default:
                gy5Var = new bb5(context, py5Var.H0);
                break;
        }
        return j07.h(gy5Var, gy5Var, -1, -2);
    }
}
