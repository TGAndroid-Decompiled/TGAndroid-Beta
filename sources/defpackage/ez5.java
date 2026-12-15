package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ez5 extends zf9 {
    public final jz5 c;

    public ez5(jz5 jz5Var) {
        this.c = jz5Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int b = bh9Var.b();
        jz5 jz5Var = this.c;
        if (b == jz5Var.n1) {
            if (jz5Var.h1.admin_id != wkc.h(jz5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < jz5Var.s1 || b >= jz5Var.t1) {
            if (b >= jz5Var.E1 && b < jz5Var.F1) {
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
        jz5 jz5Var = this.c;
        if (i != jz5Var.m1 && i != jz5Var.D1 && i != jz5Var.r1 && i != jz5Var.k1) {
            if (i != jz5Var.n1) {
                if (i < jz5Var.E1 || i >= jz5Var.F1) {
                    if (i < jz5Var.s1 || i >= jz5Var.t1) {
                        if (i != jz5Var.o1 && i != jz5Var.p1) {
                            if (i == jz5Var.x1) {
                                return 3;
                            }
                            if (i == jz5Var.y1) {
                                return 4;
                            }
                            if (i == jz5Var.z1) {
                                return 5;
                            }
                            if (i != 0 && i != jz5Var.A1 && i != jz5Var.B1) {
                                if (i == jz5Var.q1) {
                                    return 7;
                                }
                                if (i == jz5Var.C1) {
                                    return 8;
                                }
                                if (i == jz5Var.l1) {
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
    public final void t(defpackage.bh9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez5.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        oo4 oo4Var;
        az5 az5Var;
        Context context = viewGroup.getContext();
        jz5 jz5Var = this.c;
        switch (i) {
            case 1:
                az5Var = new hz5(context);
                break;
            case 2:
                int i2 = vxb.U6;
                View wlaVar = new wla(context, vxb.v0(null, i2, false), 0);
                xyb.h(i2, null, wlaVar);
                az5Var = wlaVar;
                break;
            case 3:
                az5 az5Var2 = new az5(this, context, jz5Var.K1, jz5Var, jz5Var.X1);
                az5Var2.setDelegate(new dz5(this));
                az5Var2.setLayoutParams(new ng9(-1, -2));
                az5Var = az5Var2;
                break;
            case 4:
                az5Var = new iz5(jz5Var, context);
                break;
            case 5:
                oo4 oo4Var2 = new oo4(context, null);
                oo4Var2.setIsSingleCell(true);
                oo4Var2.setViewType(10);
                oo4Var2.x = false;
                oo4Var2.setPaddingLeft(bm.M(10.0f));
                oo4Var = oo4Var2;
                az5Var = oo4Var;
                break;
            case 6:
                oo4Var = new n82(context, (byte) 10);
                az5Var = oo4Var;
                break;
            case 7:
                az5Var = new wla(context, (ms9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                xyb.X(textView, vxb.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, x2f.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                az5Var = frameLayout;
                break;
            case 9:
                az5Var = new gz5(jz5Var, context);
                break;
            default:
                az5Var = new sb5(context, jz5Var.H0);
                break;
        }
        return a37.h(az5Var, az5Var, -1, -2);
    }
}
