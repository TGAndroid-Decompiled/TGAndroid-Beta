package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class rw5 extends kc9 {
    public final ww5 c;

    public rw5(ww5 ww5Var) {
        this.c = ww5Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int b = od9Var.b();
        ww5 ww5Var = this.c;
        if (b == ww5Var.n1) {
            if (ww5Var.h1.admin_id != xgc.h(ww5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < ww5Var.s1 || b >= ww5Var.t1) {
            if (b >= ww5Var.E1 && b < ww5Var.F1) {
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
        ww5 ww5Var = this.c;
        if (i != ww5Var.m1 && i != ww5Var.D1 && i != ww5Var.r1 && i != ww5Var.k1) {
            if (i != ww5Var.n1) {
                if (i < ww5Var.E1 || i >= ww5Var.F1) {
                    if (i < ww5Var.s1 || i >= ww5Var.t1) {
                        if (i != ww5Var.o1 && i != ww5Var.p1) {
                            if (i == ww5Var.x1) {
                                return 3;
                            }
                            if (i == ww5Var.y1) {
                                return 4;
                            }
                            if (i == ww5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != ww5Var.A1 && i != ww5Var.B1) {
                                if (i == ww5Var.q1) {
                                    return 7;
                                }
                                if (i == ww5Var.C1) {
                                    return 8;
                                }
                                if (i == ww5Var.l1) {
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
    public final void t(defpackage.od9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw5.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        kn4 kn4Var;
        mw5 mw5Var;
        Context context = viewGroup.getContext();
        ww5 ww5Var = this.c;
        switch (i) {
            case 1:
                mw5Var = new uw5(context);
                break;
            case 2:
                int i2 = wtb.a7;
                View eiaVar = new eia(context, wtb.w0(null, i2, false), 0);
                uub.h(i2, null, eiaVar);
                mw5Var = eiaVar;
                break;
            case 3:
                mw5 mw5Var2 = new mw5(this, context, ww5Var.K1, ww5Var, ww5Var.X1);
                mw5Var2.setDelegate(new qw5(this));
                mw5Var2.setLayoutParams(new ad9(-1, -2));
                mw5Var = mw5Var2;
                break;
            case 4:
                mw5Var = new vw5(ww5Var, context);
                break;
            case 5:
                kn4 kn4Var2 = new kn4(context, null);
                kn4Var2.setIsSingleCell(true);
                kn4Var2.setViewType(10);
                kn4Var2.x = false;
                kn4Var2.setPaddingLeft(ol.M(10.0f));
                kn4Var = kn4Var2;
                mw5Var = kn4Var;
                break;
            case 6:
                kn4Var = new h82(context, (byte) 10);
                mw5Var = kn4Var;
                break;
            case 7:
                mw5Var = new eia(context, (cn9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                uub.X(textView, wtb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, sye.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                mw5Var = frameLayout;
                break;
            case 9:
                mw5Var = new tw5(ww5Var, context);
                break;
            default:
                mw5Var = new g95(context, ww5Var.H0);
                break;
        }
        return my6.h(mw5Var, mw5Var, -1, -2);
    }
}
