package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class so6 extends be9 {
    public final Context c;
    public final to6 d;

    public so6(to6 to6Var, Context context) {
        this.d = to6Var;
        this.c = context;
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int b = ef9Var.b();
        to6 to6Var = this.d;
        if (to6Var.R != b && to6Var.y != b) {
            if (b < to6Var.E || b >= to6Var.F) {
                if ((b < to6Var.I || b >= to6Var.J) && b != to6Var.O) {
                    if (b >= to6Var.V && b < to6Var.W) {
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
        to6 to6Var = this.d;
        if (i == to6Var.r) {
            return 0;
        }
        if (i != to6Var.s && i != to6Var.M && i != to6Var.T && i != to6Var.Q) {
            if (i == to6Var.w) {
                return 2;
            }
            if (i == to6Var.y) {
                return 3;
            }
            if (i != to6Var.x && i != to6Var.K && i != to6Var.N && i != to6Var.S && i != to6Var.U) {
                if (i < to6Var.E || i >= to6Var.F) {
                    if (i >= to6Var.I && i < to6Var.J) {
                        return 5;
                    }
                    if (i == to6Var.G) {
                        return 6;
                    }
                    if (i == to6Var.L) {
                        return 7;
                    }
                    if (i == to6Var.O) {
                        return 8;
                    }
                    if (i == to6Var.P) {
                        return 9;
                    }
                    if (i != to6Var.R) {
                        if (i < to6Var.V || i >= to6Var.W) {
                            if (i == to6Var.H) {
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
    public final void t(defpackage.ef9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so6.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        w96 w96Var;
        nvb nvbVar;
        nvb nvbVar2;
        int i2;
        to6 to6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                w96Var = new vj5(context, 23);
                break;
            case 2:
                w96 w96Var2 = new w96(this.c, to6Var, null, true, to6Var.h);
                w96Var2.setPermanent(true);
                w96Var2.setDelegate(new ro6(this, w96Var2));
                w96Var = w96Var2;
                break;
            case 3:
                nvbVar = ((e) to6Var).resourceProvider;
                w96Var = new h43(64, nvbVar, context);
                break;
            case 4:
                w96Var = new xja(context, (to9) null);
                break;
            case 5:
                w96Var = new qo6(to6Var, context);
                break;
            case 6:
                wn4 wn4Var = new wn4(context, null);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(9);
                wn4Var.x = false;
                w96Var = wn4Var;
                break;
            case 7:
                w96Var = new xja(context, (to9) null);
                break;
            case 8:
                iub iubVar = new iub(context);
                iubVar.b(fg6.M0(2131751533, null), false);
                qwb.X(iubVar.getTextView(), svb.p7, null);
                w96Var = iubVar;
                break;
            case 9:
                w96Var = new atb(context);
                break;
            case 10:
                w96Var = new co6(this.c, 8, 6, false, null);
                break;
            case 11:
                nvbVar2 = ((e) to6Var).resourceProvider;
                w96Var = new atb(context, nvbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new mo6(context), n0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                qwb.X(textView, svb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (to6Var.h) {
                    i2 = 2131746547;
                } else {
                    i2 = 2131746548;
                }
                textView.setText(fg6.M0(i2, null));
                b6Var.addView(textView, n0f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                w96Var = b6Var;
                break;
        }
        return ez6.h(w96Var, w96Var, -1, -2);
    }
}
