package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class bm6 extends t99 {
    public final Context c;
    public final cm6 d;

    public bm6(cm6 cm6Var, Context context) {
        this.d = cm6Var;
        this.c = context;
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int b = xa9Var.b();
        cm6 cm6Var = this.d;
        if (cm6Var.R != b && cm6Var.y != b) {
            if (b < cm6Var.E || b >= cm6Var.F) {
                if ((b < cm6Var.I || b >= cm6Var.J) && b != cm6Var.O) {
                    if (b >= cm6Var.V && b < cm6Var.W) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.d.Y;
    }

    @Override
    public final int d(int i) {
        cm6 cm6Var = this.d;
        if (i == cm6Var.r) {
            return 0;
        }
        if (i != cm6Var.s && i != cm6Var.M && i != cm6Var.T && i != cm6Var.Q) {
            if (i == cm6Var.w) {
                return 2;
            }
            if (i == cm6Var.y) {
                return 3;
            }
            if (i != cm6Var.x && i != cm6Var.K && i != cm6Var.N && i != cm6Var.S && i != cm6Var.U) {
                if (i < cm6Var.E || i >= cm6Var.F) {
                    if (i >= cm6Var.I && i < cm6Var.J) {
                        return 5;
                    }
                    if (i == cm6Var.G) {
                        return 6;
                    }
                    if (i == cm6Var.L) {
                        return 7;
                    }
                    if (i == cm6Var.O) {
                        return 8;
                    }
                    if (i == cm6Var.P) {
                        return 9;
                    }
                    if (i != cm6Var.R) {
                        if (i < cm6Var.V || i >= cm6Var.W) {
                            if (i == cm6Var.H) {
                                return 11;
                            }
                            return 1;
                        }
                        return 10;
                    }
                    return 10;
                }
                return 5;
            }
            return 4;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.xa9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm6.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        g76 g76Var;
        wqb wqbVar;
        wqb wqbVar2;
        int i2;
        cm6 cm6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                g76Var = new fh5(context, 23);
                break;
            case 2:
                g76 g76Var2 = new g76(this.c, cm6Var, null, true, cm6Var.h);
                g76Var2.setPermanent(true);
                g76Var2.setDelegate(new am6(this, g76Var2));
                g76Var = g76Var2;
                break;
            case 3:
                wqbVar = ((e) cm6Var).resourceProvider;
                g76Var = new l33(64, wqbVar, context);
                break;
            case 4:
                g76Var = new kfa(context, (mk9) null);
                break;
            case 5:
                g76Var = new zl6(cm6Var, context);
                break;
            case 6:
                xl4 xl4Var = new xl4(context, null);
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(9);
                xl4Var.x = false;
                g76Var = xl4Var;
                break;
            case 7:
                g76Var = new kfa(context, (mk9) null);
                break;
            case 8:
                rpb rpbVar = new rpb(context);
                rpbVar.b(nd6.M0(2131751508, null), false);
                asb.X(rpbVar.getTextView(), brb.p7, null);
                g76Var = rpbVar;
                break;
            case 9:
                g76Var = new job(context);
                break;
            case 10:
                g76Var = new ll6(this.c, 8, 6, false, null);
                break;
            case 11:
                wqbVar2 = ((e) cm6Var).resourceProvider;
                g76Var = new job(context, wqbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new vl6(context), dve.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                asb.X(textView, brb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (cm6Var.h) {
                    i2 = 2131746567;
                } else {
                    i2 = 2131746568;
                }
                textView.setText(nd6.M0(i2, null));
                b6Var.addView(textView, dve.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                g76Var = b6Var;
                break;
        }
        return ow6.h(g76Var, g76Var, -1, -2);
    }
}
