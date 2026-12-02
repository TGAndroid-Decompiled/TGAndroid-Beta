package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class bo6 extends lc9 {
    public final Context c;
    public final co6 d;

    public bo6(co6 co6Var, Context context) {
        this.d = co6Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        co6 co6Var = this.d;
        if (co6Var.R != b && co6Var.y != b) {
            if (b < co6Var.E || b >= co6Var.F) {
                if ((b < co6Var.I || b >= co6Var.J) && b != co6Var.O) {
                    if (b >= co6Var.V && b < co6Var.W) {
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
        co6 co6Var = this.d;
        if (i == co6Var.r) {
            return 0;
        }
        if (i != co6Var.s && i != co6Var.M && i != co6Var.T && i != co6Var.Q) {
            if (i == co6Var.w) {
                return 2;
            }
            if (i == co6Var.y) {
                return 3;
            }
            if (i != co6Var.x && i != co6Var.K && i != co6Var.N && i != co6Var.S && i != co6Var.U) {
                if (i < co6Var.E || i >= co6Var.F) {
                    if (i >= co6Var.I && i < co6Var.J) {
                        return 5;
                    }
                    if (i == co6Var.G) {
                        return 6;
                    }
                    if (i == co6Var.L) {
                        return 7;
                    }
                    if (i == co6Var.O) {
                        return 8;
                    }
                    if (i == co6Var.P) {
                        return 9;
                    }
                    if (i != co6Var.R) {
                        if (i < co6Var.V || i >= co6Var.W) {
                            if (i == co6Var.H) {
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
    public final void t(defpackage.pd9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo6.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        g96 g96Var;
        stb stbVar;
        stb stbVar2;
        int i2;
        co6 co6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                g96Var = new gj5(context, 23);
                break;
            case 2:
                g96 g96Var2 = new g96(this.c, co6Var, null, true, co6Var.h);
                g96Var2.setPermanent(true);
                g96Var2.setDelegate(new ao6(this, g96Var2));
                g96Var = g96Var2;
                break;
            case 3:
                stbVar = ((e) co6Var).resourceProvider;
                g96Var = new c43(64, stbVar, context);
                break;
            case 4:
                g96Var = new fia(context, (dn9) null);
                break;
            case 5:
                g96Var = new zn6(co6Var, context);
                break;
            case 6:
                ln4 ln4Var = new ln4(context, null);
                ln4Var.setIsSingleCell(true);
                ln4Var.setViewType(9);
                ln4Var.x = false;
                g96Var = ln4Var;
                break;
            case 7:
                g96Var = new fia(context, (dn9) null);
                break;
            case 8:
                osb osbVar = new osb(context);
                osbVar.b(pf6.M0(2131751532, null), false);
                vub.X(osbVar.getTextView(), xtb.p7, null);
                g96Var = osbVar;
                break;
            case 9:
                g96Var = new grb(context);
                break;
            case 10:
                g96Var = new ln6(this.c, 8, 6, false, null);
                break;
            case 11:
                stbVar2 = ((e) co6Var).resourceProvider;
                g96Var = new grb(context, stbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new vn6(context), tye.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                vub.X(textView, xtb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (co6Var.h) {
                    i2 = 2131746586;
                } else {
                    i2 = 2131746587;
                }
                textView.setText(pf6.M0(i2, null));
                b6Var.addView(textView, tye.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                g96Var = b6Var;
                break;
        }
        return ny6.h(g96Var, g96Var, -1, -2);
    }
}
