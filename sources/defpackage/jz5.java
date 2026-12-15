package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class jz5 extends fg9 {
    public final oz5 c;

    public jz5(oz5 oz5Var) {
        this.c = oz5Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int b = hh9Var.b();
        oz5 oz5Var = this.c;
        if (b == oz5Var.n1) {
            if (oz5Var.h1.admin_id != ilc.h(oz5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < oz5Var.s1 || b >= oz5Var.t1) {
            if (b >= oz5Var.E1 && b < oz5Var.F1) {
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
        oz5 oz5Var = this.c;
        if (i != oz5Var.m1 && i != oz5Var.D1 && i != oz5Var.r1 && i != oz5Var.k1) {
            if (i != oz5Var.n1) {
                if (i < oz5Var.E1 || i >= oz5Var.F1) {
                    if (i < oz5Var.s1 || i >= oz5Var.t1) {
                        if (i != oz5Var.o1 && i != oz5Var.p1) {
                            if (i == oz5Var.x1) {
                                return 3;
                            }
                            if (i == oz5Var.y1) {
                                return 4;
                            }
                            if (i == oz5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != oz5Var.A1 && i != oz5Var.B1) {
                                if (i == oz5Var.q1) {
                                    return 7;
                                }
                                if (i == oz5Var.C1) {
                                    return 8;
                                }
                                if (i == oz5Var.l1) {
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
    public final void t(defpackage.hh9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz5.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        ro4 ro4Var;
        fz5 fz5Var;
        Context context = viewGroup.getContext();
        oz5 oz5Var = this.c;
        switch (i) {
            case 1:
                fz5Var = new mz5(context);
                break;
            case 2:
                int i2 = gyb.U6;
                View cmaVar = new cma(context, gyb.v0(null, i2, false), 0);
                izb.h(i2, null, cmaVar);
                fz5Var = cmaVar;
                break;
            case 3:
                fz5 fz5Var2 = new fz5(this, context, oz5Var.K1, oz5Var, oz5Var.X1);
                fz5Var2.setDelegate(new iz5(this));
                fz5Var2.setLayoutParams(new tg9(-1, -2));
                fz5Var = fz5Var2;
                break;
            case 4:
                fz5Var = new nz5(oz5Var, context);
                break;
            case 5:
                ro4 ro4Var2 = new ro4(context, null);
                ro4Var2.setIsSingleCell(true);
                ro4Var2.setViewType(10);
                ro4Var2.x = false;
                ro4Var2.setPaddingLeft(bm.M(10.0f));
                ro4Var = ro4Var2;
                fz5Var = ro4Var;
                break;
            case 6:
                ro4Var = new n82(context, (byte) 10);
                fz5Var = ro4Var;
                break;
            case 7:
                fz5Var = new cma(context, (ss9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                izb.X(textView, gyb.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, l3f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                fz5Var = frameLayout;
                break;
            case 9:
                fz5Var = new lz5(oz5Var, context);
                break;
            default:
                fz5Var = new yb5(context, oz5Var.H0);
                break;
        }
        return g37.h(fz5Var, fz5Var, -1, -2);
    }
}
