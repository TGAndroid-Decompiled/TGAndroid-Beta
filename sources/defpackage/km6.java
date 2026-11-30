package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class km6 extends qa9 {
    public final Context c;
    public final lm6 d;

    public km6(lm6 lm6Var, Context context) {
        this.d = lm6Var;
        this.c = context;
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int b = ub9Var.b();
        lm6 lm6Var = this.d;
        if (lm6Var.R != b && lm6Var.y != b) {
            if (b < lm6Var.E || b >= lm6Var.F) {
                if ((b < lm6Var.I || b >= lm6Var.J) && b != lm6Var.O) {
                    if (b >= lm6Var.V && b < lm6Var.W) {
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
        lm6 lm6Var = this.d;
        if (i == lm6Var.r) {
            return 0;
        }
        if (i != lm6Var.s && i != lm6Var.M && i != lm6Var.T && i != lm6Var.Q) {
            if (i == lm6Var.w) {
                return 2;
            }
            if (i == lm6Var.y) {
                return 3;
            }
            if (i != lm6Var.x && i != lm6Var.K && i != lm6Var.N && i != lm6Var.S && i != lm6Var.U) {
                if (i < lm6Var.E || i >= lm6Var.F) {
                    if (i >= lm6Var.I && i < lm6Var.J) {
                        return 5;
                    }
                    if (i == lm6Var.G) {
                        return 6;
                    }
                    if (i == lm6Var.L) {
                        return 7;
                    }
                    if (i == lm6Var.O) {
                        return 8;
                    }
                    if (i == lm6Var.P) {
                        return 9;
                    }
                    if (i != lm6Var.R) {
                        if (i < lm6Var.V || i >= lm6Var.W) {
                            if (i == lm6Var.H) {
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
    public final void t(defpackage.ub9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km6.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        p76 p76Var;
        trb trbVar;
        trb trbVar2;
        int i2;
        lm6 lm6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                p76Var = new oh5(context, 23);
                break;
            case 2:
                p76 p76Var2 = new p76(this.c, lm6Var, null, true, lm6Var.h);
                p76Var2.setPermanent(true);
                p76Var2.setDelegate(new jm6(this, p76Var2));
                p76Var = p76Var2;
                break;
            case 3:
                trbVar = ((e) lm6Var).resourceProvider;
                p76Var = new p23(64, trbVar, context);
                break;
            case 4:
                p76Var = new kga(context, (jl9) null);
                break;
            case 5:
                p76Var = new im6(lm6Var, context);
                break;
            case 6:
                ul4 ul4Var = new ul4(context, null);
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(9);
                ul4Var.x = false;
                p76Var = ul4Var;
                break;
            case 7:
                p76Var = new kga(context, (jl9) null);
                break;
            case 8:
                oqb oqbVar = new oqb(context);
                oqbVar.b(xd6.M0(2131751532, null), false);
                vsb.X(oqbVar.getTextView(), xrb.p7, null);
                p76Var = oqbVar;
                break;
            case 9:
                p76Var = new fpb(context);
                break;
            case 10:
                p76Var = new ul6(this.c, 8, 6, false, null);
                break;
            case 11:
                trbVar2 = ((e) lm6Var).resourceProvider;
                p76Var = new fpb(context, trbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new em6(context), rwe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                vsb.X(textView, xrb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (lm6Var.h) {
                    i2 = 2131746591;
                } else {
                    i2 = 2131746592;
                }
                textView.setText(xd6.M0(i2, null));
                b6Var.addView(textView, rwe.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                p76Var = b6Var;
                break;
        }
        return uv6.h(p76Var, p76Var, -1, -2);
    }
}
