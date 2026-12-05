package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class mo6 extends sd9 {
    public final Context c;
    public final no6 d;

    public mo6(no6 no6Var, Context context) {
        this.d = no6Var;
        this.c = context;
    }

    @Override
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int b = ue9Var.b();
        no6 no6Var = this.d;
        if (no6Var.R != b && no6Var.y != b) {
            if (b < no6Var.E || b >= no6Var.F) {
                if ((b < no6Var.I || b >= no6Var.J) && b != no6Var.O) {
                    if (b >= no6Var.V && b < no6Var.W) {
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
        no6 no6Var = this.d;
        if (i == no6Var.r) {
            return 0;
        }
        if (i != no6Var.s && i != no6Var.M && i != no6Var.T && i != no6Var.Q) {
            if (i == no6Var.w) {
                return 2;
            }
            if (i == no6Var.y) {
                return 3;
            }
            if (i != no6Var.x && i != no6Var.K && i != no6Var.N && i != no6Var.S && i != no6Var.U) {
                if (i < no6Var.E || i >= no6Var.F) {
                    if (i >= no6Var.I && i < no6Var.J) {
                        return 5;
                    }
                    if (i == no6Var.G) {
                        return 6;
                    }
                    if (i == no6Var.L) {
                        return 7;
                    }
                    if (i == no6Var.O) {
                        return 8;
                    }
                    if (i == no6Var.P) {
                        return 9;
                    }
                    if (i != no6Var.R) {
                        if (i < no6Var.V || i >= no6Var.W) {
                            if (i == no6Var.H) {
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
    public final void t(defpackage.ue9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo6.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        r96 r96Var;
        hvb hvbVar;
        hvb hvbVar2;
        int i2;
        no6 no6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                r96Var = new pj5(context, 23);
                break;
            case 2:
                r96 r96Var2 = new r96(this.c, no6Var, null, true, no6Var.h);
                r96Var2.setPermanent(true);
                r96Var2.setDelegate(new lo6(this, r96Var2));
                r96Var = r96Var2;
                break;
            case 3:
                hvbVar = ((e) no6Var).resourceProvider;
                r96Var = new c43(64, hvbVar, context);
                break;
            case 4:
                r96Var = new mja(context, (io9) null);
                break;
            case 5:
                r96Var = new ko6(no6Var, context);
                break;
            case 6:
                vn4 vn4Var = new vn4(context, null);
                vn4Var.setIsSingleCell(true);
                vn4Var.setViewType(9);
                vn4Var.x = false;
                r96Var = vn4Var;
                break;
            case 7:
                r96Var = new mja(context, (io9) null);
                break;
            case 8:
                bub bubVar = new bub(context);
                bubVar.b(ag6.M0(2131751532, null), false);
                jwb.X(bubVar.getTextView(), lvb.p7, null);
                r96Var = bubVar;
                break;
            case 9:
                r96Var = new tsb(context);
                break;
            case 10:
                r96Var = new wn6(this.c, 8, 6, false, null);
                break;
            case 11:
                hvbVar2 = ((e) no6Var).resourceProvider;
                r96Var = new tsb(context, hvbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new go6(context), j0f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                jwb.X(textView, lvb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (no6Var.h) {
                    i2 = 2131746546;
                } else {
                    i2 = 2131746547;
                }
                textView.setText(ag6.M0(i2, null));
                b6Var.addView(textView, j0f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                r96Var = b6Var;
                break;
        }
        return wx6.h(r96Var, r96Var, -1, -2);
    }
}
