package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class s56 extends tn9 {
    public final x56 c;

    public s56(x56 x56Var) {
        this.c = x56Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int b = vo9Var.b();
        x56 x56Var = this.c;
        if (b == x56Var.q1) {
            if (x56Var.k1.admin_id != yuc.h(x56Var.a).n) {
                return true;
            }
            return false;
        } else if (b < x56Var.v1 || b >= x56Var.w1) {
            if (b >= x56Var.H1 && b < x56Var.I1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.L1;
    }

    @Override
    public final int d(int i) {
        x56 x56Var = this.c;
        if (i != x56Var.p1 && i != x56Var.G1 && i != x56Var.u1 && i != x56Var.n1) {
            if (i != x56Var.q1) {
                if (i < x56Var.H1 || i >= x56Var.I1) {
                    if (i < x56Var.v1 || i >= x56Var.w1) {
                        if (i != x56Var.r1 && i != x56Var.s1) {
                            if (i == x56Var.A1) {
                                return 3;
                            }
                            if (i == x56Var.B1) {
                                return 4;
                            }
                            if (i == x56Var.C1) {
                                return 5;
                            }
                            if (i != 0 && i != x56Var.D1 && i != x56Var.E1) {
                                if (i == x56Var.t1) {
                                    return 7;
                                }
                                if (i == x56Var.F1) {
                                    return 8;
                                }
                                if (i == x56Var.o1) {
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
    public final void t(defpackage.vo9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s56.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        nt4 nt4Var;
        o56 o56Var;
        Context context = viewGroup.getContext();
        x56 x56Var = this.c;
        switch (i) {
            case 1:
                o56Var = new v56(context);
                break;
            case 2:
                int i2 = d7c.U6;
                View quaVar = new qua(context, d7c.v0(null, i2, false), 0);
                f8c.h(i2, null, quaVar);
                o56Var = quaVar;
                break;
            case 3:
                o56 o56Var2 = new o56(this, context, x56Var.N1, x56Var, x56Var.a2);
                o56Var2.setDelegate(new r56(this));
                o56Var2.setLayoutParams(new ho9(-1, -2));
                o56Var = o56Var2;
                break;
            case 4:
                o56Var = new w56(x56Var, context);
                break;
            case 5:
                nt4 nt4Var2 = new nt4(context, null);
                nt4Var2.setIsSingleCell(true);
                nt4Var2.setViewType(10);
                nt4Var2.x = false;
                nt4Var2.setPaddingLeft(cn.M(10.0f));
                nt4Var = nt4Var2;
                o56Var = nt4Var;
                break;
            case 6:
                nt4Var = new la2(context, (byte) 10);
                o56Var = nt4Var;
                break;
            case 7:
                o56Var = new qua(context, (hd9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                f8c.X(textView, d7c.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, eff.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                o56Var = frameLayout;
                break;
            case 9:
                o56Var = new u56(x56Var, context);
                break;
            default:
                o56Var = new rh5(context, x56Var.K0);
                break;
        }
        return jz6.h(o56Var, o56Var, -1, -2);
    }
}
