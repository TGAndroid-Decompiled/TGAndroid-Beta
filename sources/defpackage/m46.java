package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class m46 extends an9 {
    public final r46 c;

    public m46(r46 r46Var) {
        this.c = r46Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int b = co9Var.b();
        r46 r46Var = this.c;
        if (b == r46Var.q1) {
            if (r46Var.k1.admin_id != ztc.h(r46Var.a).n) {
                return true;
            }
            return false;
        } else if (b < r46Var.v1 || b >= r46Var.w1) {
            if (b >= r46Var.H1 && b < r46Var.I1) {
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
        r46 r46Var = this.c;
        if (i != r46Var.p1 && i != r46Var.G1 && i != r46Var.u1 && i != r46Var.n1) {
            if (i != r46Var.q1) {
                if (i < r46Var.H1 || i >= r46Var.I1) {
                    if (i < r46Var.v1 || i >= r46Var.w1) {
                        if (i != r46Var.r1 && i != r46Var.s1) {
                            if (i == r46Var.A1) {
                                return 3;
                            }
                            if (i == r46Var.B1) {
                                return 4;
                            }
                            if (i == r46Var.C1) {
                                return 5;
                            }
                            if (i != 0 && i != r46Var.D1 && i != r46Var.E1) {
                                if (i == r46Var.t1) {
                                    return 7;
                                }
                                if (i == r46Var.F1) {
                                    return 8;
                                }
                                if (i == r46Var.o1) {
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
    public final void t(defpackage.co9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m46.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        js4 js4Var;
        i46 i46Var;
        Context context = viewGroup.getContext();
        r46 r46Var = this.c;
        switch (i) {
            case 1:
                i46Var = new p46(context);
                break;
            case 2:
                int i2 = j6c.U6;
                View auaVar = new aua(context, j6c.v0(null, i2, false), 0);
                m7c.h(i2, null, auaVar);
                i46Var = auaVar;
                break;
            case 3:
                i46 i46Var2 = new i46(this, context, r46Var.N1, r46Var, r46Var.a2);
                i46Var2.setDelegate(new l46(this));
                i46Var2.setLayoutParams(new on9(-1, -2));
                i46Var = i46Var2;
                break;
            case 4:
                i46Var = new q46(r46Var, context);
                break;
            case 5:
                js4 js4Var2 = new js4(context, null);
                js4Var2.setIsSingleCell(true);
                js4Var2.setViewType(10);
                js4Var2.x = false;
                js4Var2.setPaddingLeft(cm.M(10.0f));
                js4Var = js4Var2;
                i46Var = js4Var;
                break;
            case 6:
                js4Var = new q92(context, (byte) 10);
                i46Var = js4Var;
                break;
            case 7:
                i46Var = new aua(context, (le9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                m7c.X(textView, j6c.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, zdf.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                i46Var = frameLayout;
                break;
            case 9:
                i46Var = new o46(r46Var, context);
                break;
            default:
                i46Var = new og5(context, r46Var.K0);
                break;
        }
        return ny6.g(i46Var, i46Var, -1, -2);
    }
}
