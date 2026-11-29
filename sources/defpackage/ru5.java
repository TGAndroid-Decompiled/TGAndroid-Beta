package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ru5 extends t99 {
    public final wu5 c;

    public ru5(wu5 wu5Var) {
        this.c = wu5Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int b = xa9Var.b();
        wu5 wu5Var = this.c;
        if (b == wu5Var.r1) {
            if (wu5Var.l1.admin_id != aec.h(wu5Var.a).n) {
                return true;
            }
            return false;
        } else if (b < wu5Var.w1 || b >= wu5Var.x1) {
            if (b >= wu5Var.I1 && b < wu5Var.J1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.M1;
    }

    @Override
    public final int d(int i) {
        wu5 wu5Var = this.c;
        if (i != wu5Var.q1 && i != wu5Var.H1 && i != wu5Var.v1 && i != wu5Var.o1) {
            if (i != wu5Var.r1) {
                if (i < wu5Var.I1 || i >= wu5Var.J1) {
                    if (i < wu5Var.w1 || i >= wu5Var.x1) {
                        if (i != wu5Var.s1 && i != wu5Var.t1) {
                            if (i == wu5Var.B1) {
                                return 3;
                            }
                            if (i == wu5Var.C1) {
                                return 4;
                            }
                            if (i == wu5Var.D1) {
                                return 5;
                            }
                            if (i != 0 && i != wu5Var.E1 && i != wu5Var.F1) {
                                if (i == wu5Var.u1) {
                                    return 7;
                                }
                                if (i == wu5Var.G1) {
                                    return 8;
                                }
                                if (i == wu5Var.p1) {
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
    public final void t(defpackage.xa9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru5.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        xl4 xl4Var;
        nu5 nu5Var;
        Context context = viewGroup.getContext();
        wu5 wu5Var = this.c;
        switch (i) {
            case 1:
                nu5Var = new uu5(context);
                break;
            case 2:
                int i2 = brb.a7;
                View kfaVar = new kfa(context, brb.w0(null, i2, false), 0);
                asb.h(i2, null, kfaVar);
                nu5Var = kfaVar;
                break;
            case 3:
                nu5 nu5Var2 = new nu5(this, context, wu5Var.O1, wu5Var, wu5Var.b2);
                nu5Var2.setDelegate(new qu5(this));
                nu5Var2.setLayoutParams(new ja9(-1, -2));
                nu5Var = nu5Var2;
                break;
            case 4:
                nu5Var = new vu5(wu5Var, context);
                break;
            case 5:
                xl4 xl4Var2 = new xl4(context, null);
                xl4Var2.setIsSingleCell(true);
                xl4Var2.setViewType(10);
                xl4Var2.x = false;
                xl4Var2.setPaddingLeft(hm.L(10.0f));
                xl4Var = xl4Var2;
                nu5Var = xl4Var;
                break;
            case 6:
                xl4Var = new w72(context, (byte) 10);
                nu5Var = xl4Var;
                break;
            case 7:
                nu5Var = new kfa(context, (mk9) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                asb.X(textView, brb.y6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, dve.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                nu5Var = frameLayout;
                break;
            case 9:
                nu5Var = new tu5(wu5Var, context);
                break;
            default:
                nu5Var = new h75(context, wu5Var.J0);
                break;
        }
        return ow6.h(nu5Var, nu5Var, -1, -2);
    }
}
