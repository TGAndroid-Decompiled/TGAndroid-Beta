package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class v56 extends to9 {
    public final a66 c;

    public v56(a66 a66Var) {
        this.c = a66Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int b = vp9Var.b();
        a66 a66Var = this.c;
        if (b == a66Var.q1) {
            if (a66Var.k1.admin_id != hwc.h(a66Var.a).n) {
                return true;
            }
            return false;
        } else if (b < a66Var.v1 || b >= a66Var.w1) {
            if (b >= a66Var.H1 && b < a66Var.I1) {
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
        a66 a66Var = this.c;
        if (i != a66Var.p1 && i != a66Var.G1 && i != a66Var.u1 && i != a66Var.n1) {
            if (i != a66Var.q1) {
                if (i < a66Var.H1 || i >= a66Var.I1) {
                    if (i < a66Var.v1 || i >= a66Var.w1) {
                        if (i != a66Var.r1 && i != a66Var.s1) {
                            if (i == a66Var.A1) {
                                return 3;
                            }
                            if (i == a66Var.B1) {
                                return 4;
                            }
                            if (i == a66Var.C1) {
                                return 5;
                            }
                            if (i != 0 && i != a66Var.D1 && i != a66Var.E1) {
                                if (i == a66Var.t1) {
                                    return 7;
                                }
                                if (i == a66Var.F1) {
                                    return 8;
                                }
                                if (i == a66Var.o1) {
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
    public final void t(defpackage.vp9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v56.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        pt4 pt4Var;
        r56 r56Var;
        Context context = viewGroup.getContext();
        a66 a66Var = this.c;
        switch (i) {
            case 1:
                r56Var = new y56(context);
                break;
            case 2:
                int i2 = l8c.U6;
                View qvaVar = new qva(context, l8c.v0(null, i2, false), 0);
                n9c.h(i2, null, qvaVar);
                r56Var = qvaVar;
                break;
            case 3:
                r56 r56Var2 = new r56(this, context, a66Var.N1, a66Var, a66Var.a2);
                r56Var2.setDelegate(new u56(this));
                r56Var2.setLayoutParams(new hp9(-1, -2));
                r56Var = r56Var2;
                break;
            case 4:
                r56Var = new z56(a66Var, context);
                break;
            case 5:
                pt4 pt4Var2 = new pt4(context, null);
                pt4Var2.setIsSingleCell(true);
                pt4Var2.setViewType(10);
                pt4Var2.x = false;
                pt4Var2.setPaddingLeft(cn.M(10.0f));
                pt4Var = pt4Var2;
                r56Var = pt4Var;
                break;
            case 6:
                pt4Var = new na2(context, (byte) 10);
                r56Var = pt4Var;
                break;
            case 7:
                r56Var = new qva(context, (dg9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                n9c.X(textView, l8c.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, mgf.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                r56Var = frameLayout;
                break;
            case 9:
                r56Var = new x56(a66Var, context);
                break;
            default:
                r56Var = new vh5(context, a66Var.K0);
                break;
        }
        return yz6.g(r56Var, r56Var, -1, -2);
    }
}
