package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class nr6 extends ai9 {
    public final Context c;
    public final or6 d;

    public nr6(or6 or6Var, Context context) {
        this.d = or6Var;
        this.c = context;
    }

    @Override
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int b = cj9Var.b();
        or6 or6Var = this.d;
        if (or6Var.R != b && or6Var.y != b) {
            if (b < or6Var.E || b >= or6Var.F) {
                if ((b < or6Var.I || b >= or6Var.J) && b != or6Var.O) {
                    if (b >= or6Var.V && b < or6Var.W) {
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
        or6 or6Var = this.d;
        if (i == or6Var.r) {
            return 0;
        }
        if (i != or6Var.s && i != or6Var.M && i != or6Var.T && i != or6Var.Q) {
            if (i == or6Var.w) {
                return 2;
            }
            if (i == or6Var.y) {
                return 3;
            }
            if (i != or6Var.x && i != or6Var.K && i != or6Var.N && i != or6Var.S && i != or6Var.U) {
                if (i < or6Var.E || i >= or6Var.F) {
                    if (i >= or6Var.I && i < or6Var.J) {
                        return 5;
                    }
                    if (i == or6Var.G) {
                        return 6;
                    }
                    if (i == or6Var.L) {
                        return 7;
                    }
                    if (i == or6Var.O) {
                        return 8;
                    }
                    if (i == or6Var.P) {
                        return 9;
                    }
                    if (i != or6Var.R) {
                        if (i < or6Var.V || i >= or6Var.W) {
                            if (i == or6Var.H) {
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
    public final void t(defpackage.cj9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr6.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        oc6 oc6Var;
        k0c k0cVar;
        k0c k0cVar2;
        int i2;
        or6 or6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                oc6Var = new jm5(context, 23);
                break;
            case 2:
                oc6 oc6Var2 = new oc6(this.c, or6Var, null, true, or6Var.h);
                oc6Var2.setPermanent(true);
                oc6Var2.setDelegate(new mr6(this, oc6Var2));
                oc6Var = oc6Var2;
                break;
            case 3:
                k0cVar = ((e) or6Var).resourceProvider;
                oc6Var = new u43(64, k0cVar, context);
                break;
            case 4:
                oc6Var = new aoa(context, (nu9) null);
                break;
            case 5:
                oc6Var = new lr6(or6Var, context);
                break;
            case 6:
                po4 po4Var = new po4(context, null);
                po4Var.setIsSingleCell(true);
                po4Var.setViewType(9);
                po4Var.x = false;
                oc6Var = po4Var;
                break;
            case 7:
                oc6Var = new aoa(context, (nu9) null);
                break;
            case 8:
                fzb fzbVar = new fzb(context);
                fzbVar.b(wi6.M0(2131751531, null), false);
                r1c.X(fzbVar.getTextView(), p0c.j7, null);
                oc6Var = fzbVar;
                break;
            case 9:
                oc6Var = new wxb(context);
                break;
            case 10:
                oc6Var = new xq6(8, 6, null, this.c, false);
                break;
            case 11:
                k0cVar2 = ((e) or6Var).resourceProvider;
                oc6Var = new wxb(context, k0cVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new hr6(context), o6f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                r1c.X(textView, p0c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (or6Var.h) {
                    i2 = 2131746464;
                } else {
                    i2 = 2131746465;
                }
                textView.setText(wi6.M0(i2, null));
                b6Var.addView(textView, o6f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                oc6Var = b6Var;
                break;
        }
        return j47.h(oc6Var, oc6Var, -1, -2);
    }
}
