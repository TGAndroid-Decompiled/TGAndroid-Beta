package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class n56 extends no9 {
    public final s56 c;

    public n56(s56 s56Var) {
        this.c = s56Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int b = pp9Var.b();
        s56 s56Var = this.c;
        if (b == s56Var.q1) {
            if (s56Var.k1.admin_id != mfe.h(s56Var.a).n) {
                return true;
            }
            return false;
        } else if (b < s56Var.v1 || b >= s56Var.w1) {
            if (b >= s56Var.H1 && b < s56Var.I1) {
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
        s56 s56Var = this.c;
        if (i != s56Var.p1 && i != s56Var.G1 && i != s56Var.u1 && i != s56Var.n1) {
            if (i != s56Var.q1) {
                if (i < s56Var.H1 || i >= s56Var.I1) {
                    if (i < s56Var.v1 || i >= s56Var.w1) {
                        if (i != s56Var.r1 && i != s56Var.s1) {
                            if (i == s56Var.A1) {
                                return 3;
                            }
                            if (i == s56Var.B1) {
                                return 4;
                            }
                            if (i == s56Var.C1) {
                                return 5;
                            }
                            if (i != 0 && i != s56Var.D1 && i != s56Var.E1) {
                                if (i == s56Var.t1) {
                                    return 7;
                                }
                                if (i == s56Var.F1) {
                                    return 8;
                                }
                                if (i == s56Var.o1) {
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
    public final void t(defpackage.pp9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n56.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        it4 it4Var;
        j56 j56Var;
        Context context = viewGroup.getContext();
        s56 s56Var = this.c;
        switch (i) {
            case 1:
                j56Var = new q56(context);
                break;
            case 2:
                int i2 = ord.U6;
                View ivaVar = new iva(context, ord.v0(null, i2, false), 0);
                qsd.h(i2, null, ivaVar);
                j56Var = ivaVar;
                break;
            case 3:
                j56 j56Var2 = new j56(this, context, s56Var.N1, s56Var, s56Var.a2);
                j56Var2.setDelegate(new m56(this));
                j56Var2.setLayoutParams(new bp9(-1, -2));
                j56Var = j56Var2;
                break;
            case 4:
                j56Var = new r56(s56Var, context);
                break;
            case 5:
                it4 it4Var2 = new it4(context, null);
                it4Var2.setIsSingleCell(true);
                it4Var2.setViewType(10);
                it4Var2.x = false;
                it4Var2.setPaddingLeft(an.M(10.0f));
                it4Var = it4Var2;
                j56Var = it4Var;
                break;
            case 6:
                it4Var = new ga2(context, (byte) 10);
                j56Var = it4Var;
                break;
            case 7:
                j56Var = new iva(context, (de9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                qsd.X(textView, ord.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, tzg.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                j56Var = frameLayout;
                break;
            case 9:
                j56Var = new p56(s56Var, context);
                break;
            default:
                j56Var = new mh5(context, s56Var.K0);
                break;
        }
        return qz6.h(j56Var, j56Var, -1, -2);
    }
}
