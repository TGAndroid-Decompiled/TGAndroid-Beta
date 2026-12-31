package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class lw5 extends qb9 {
    public final qw5 c;

    public lw5(qw5 qw5Var) {
        this.c = qw5Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int b = rc9Var.b();
        qw5 qw5Var = this.c;
        if (b == qw5Var.q1) {
            if (qw5Var.k1.admin_id != zhf.h(qw5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < qw5Var.v1 || b >= qw5Var.w1) {
            if (b >= qw5Var.H1 && b < qw5Var.I1) {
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
        qw5 qw5Var = this.c;
        if (i != qw5Var.p1 && i != qw5Var.G1 && i != qw5Var.u1 && i != qw5Var.n1) {
            if (i != qw5Var.q1) {
                if (i < qw5Var.H1 || i >= qw5Var.I1) {
                    if (i < qw5Var.v1 || i >= qw5Var.w1) {
                        if (i != qw5Var.r1 && i != qw5Var.s1) {
                            if (i == qw5Var.A1) {
                                return 3;
                            }
                            if (i == qw5Var.B1) {
                                return 4;
                            }
                            if (i == qw5Var.C1) {
                                return 5;
                            }
                            if (i != 0 && i != qw5Var.D1 && i != qw5Var.E1) {
                                if (i == qw5Var.t1) {
                                    return 7;
                                }
                                if (i == qw5Var.F1) {
                                    return 8;
                                }
                                if (i == qw5Var.o1) {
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
    public final void t(defpackage.rc9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw5.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        zm4 zm4Var;
        Context context = viewGroup.getContext();
        qw5 qw5Var = this.c;
        switch (i) {
            case 1:
                zm4Var = new ow5(context);
                break;
            case 2:
                int i2 = ave.U6;
                View igaVar = new iga(context, ave.v0(null, i2, false), 0);
                bwe.h(i2, null, igaVar);
                zm4Var = igaVar;
                break;
            case 3:
                jw5 jw5Var = new jw5(this, context, qw5Var.N1, qw5Var, qw5Var.a2);
                jw5Var.setDelegate(new bn3(this, (byte) 13));
                jw5Var.setLayoutParams(new dc9(-1, -2));
                zm4Var = jw5Var;
                break;
            case 4:
                zm4Var = new pw5(qw5Var, context);
                break;
            case 5:
                zm4 zm4Var2 = new zm4(context, null);
                zm4Var2.setIsSingleCell(true);
                zm4Var2.setViewType(10);
                zm4Var2.x = false;
                zm4Var2.setPaddingLeft(pm.M(10.0f));
                zm4Var = zm4Var2;
                break;
            case 6:
                zm4Var = new b72(context, (byte) 11);
                break;
            case 7:
                zm4Var = new iga(context, (dd8) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                bwe.X(textView, ave.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, g2i.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                zm4Var = frameLayout;
                break;
            case 9:
                zm4Var = new nw5(qw5Var, context);
                break;
            default:
                zm4Var = new qa5(context, qw5Var.K0);
                break;
        }
        return zo6.j(zm4Var, zm4Var, -1, -2);
    }
}
