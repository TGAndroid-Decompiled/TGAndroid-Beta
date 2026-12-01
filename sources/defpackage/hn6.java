package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class hn6 extends pb9 {
    public final Context c;
    public final in6 d;

    public hn6(in6 in6Var, Context context) {
        this.d = in6Var;
        this.c = context;
    }

    @Override
    public final void A(vc9 vc9Var) {
        View view = vc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int b = vc9Var.b();
        in6 in6Var = this.d;
        if (in6Var.R != b && in6Var.y != b) {
            if (b < in6Var.E || b >= in6Var.F) {
                if ((b < in6Var.I || b >= in6Var.J) && b != in6Var.O) {
                    if (b >= in6Var.V && b < in6Var.W) {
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
        in6 in6Var = this.d;
        if (i == in6Var.r) {
            return 0;
        }
        if (i != in6Var.s && i != in6Var.M && i != in6Var.T && i != in6Var.Q) {
            if (i == in6Var.w) {
                return 2;
            }
            if (i == in6Var.y) {
                return 3;
            }
            if (i != in6Var.x && i != in6Var.K && i != in6Var.N && i != in6Var.S && i != in6Var.U) {
                if (i < in6Var.E || i >= in6Var.F) {
                    if (i >= in6Var.I && i < in6Var.J) {
                        return 5;
                    }
                    if (i == in6Var.G) {
                        return 6;
                    }
                    if (i == in6Var.L) {
                        return 7;
                    }
                    if (i == in6Var.O) {
                        return 8;
                    }
                    if (i == in6Var.P) {
                        return 9;
                    }
                    if (i != in6Var.R) {
                        if (i < in6Var.V || i >= in6Var.W) {
                            if (i == in6Var.H) {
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
    public final void t(defpackage.vc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn6.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        l86 l86Var;
        vsb vsbVar;
        vsb vsbVar2;
        int i2;
        in6 in6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                l86Var = new li5(context, 23);
                break;
            case 2:
                l86 l86Var2 = new l86(this.c, in6Var, null, true, in6Var.h);
                l86Var2.setPermanent(true);
                l86Var2.setDelegate(new gn6(this, l86Var2));
                l86Var = l86Var2;
                break;
            case 3:
                vsbVar = ((e) in6Var).resourceProvider;
                l86Var = new j33(64, vsbVar, context);
                break;
            case 4:
                l86Var = new lha(context, (jm9) null);
                break;
            case 5:
                l86Var = new fn6(in6Var, context);
                break;
            case 6:
                rm4 rm4Var = new rm4(context, null);
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(9);
                rm4Var.x = false;
                l86Var = rm4Var;
                break;
            case 7:
                l86Var = new lha(context, (jm9) null);
                break;
            case 8:
                qrb qrbVar = new qrb(context);
                qrbVar.b(ue6.M0(2131751532, null), false);
                xtb.X(qrbVar.getTextView(), zsb.p7, null);
                l86Var = qrbVar;
                break;
            case 9:
                l86Var = new iqb(context);
                break;
            case 10:
                l86Var = new rm6(this.c, 8, 6, false, null);
                break;
            case 11:
                vsbVar2 = ((e) in6Var).resourceProvider;
                l86Var = new iqb(context, vsbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new bn6(context), rxe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                xtb.X(textView, zsb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (in6Var.h) {
                    i2 = 2131746591;
                } else {
                    i2 = 2131746592;
                }
                textView.setText(ue6.M0(i2, null));
                b6Var.addView(textView, rxe.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                l86Var = b6Var;
                break;
        }
        return rw6.h(l86Var, l86Var, -1, -2);
    }
}
