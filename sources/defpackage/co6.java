package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class co6 extends lc9 {
    public final Context c;
    public final do6 d;

    public co6(do6 do6Var, Context context) {
        this.d = do6Var;
        this.c = context;
    }

    @Override
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int b = pd9Var.b();
        do6 do6Var = this.d;
        if (do6Var.R != b && do6Var.y != b) {
            if (b < do6Var.E || b >= do6Var.F) {
                if ((b < do6Var.I || b >= do6Var.J) && b != do6Var.O) {
                    if (b >= do6Var.V && b < do6Var.W) {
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
        do6 do6Var = this.d;
        if (i == do6Var.r) {
            return 0;
        }
        if (i != do6Var.s && i != do6Var.M && i != do6Var.T && i != do6Var.Q) {
            if (i == do6Var.w) {
                return 2;
            }
            if (i == do6Var.y) {
                return 3;
            }
            if (i != do6Var.x && i != do6Var.K && i != do6Var.N && i != do6Var.S && i != do6Var.U) {
                if (i < do6Var.E || i >= do6Var.F) {
                    if (i >= do6Var.I && i < do6Var.J) {
                        return 5;
                    }
                    if (i == do6Var.G) {
                        return 6;
                    }
                    if (i == do6Var.L) {
                        return 7;
                    }
                    if (i == do6Var.O) {
                        return 8;
                    }
                    if (i == do6Var.P) {
                        return 9;
                    }
                    if (i != do6Var.R) {
                        if (i < do6Var.V || i >= do6Var.W) {
                            if (i == do6Var.H) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co6.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        h96 h96Var;
        stb stbVar;
        stb stbVar2;
        int i2;
        do6 do6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                h96Var = new hj5(context, 23);
                break;
            case 2:
                h96 h96Var2 = new h96(this.c, do6Var, null, true, do6Var.h);
                h96Var2.setPermanent(true);
                h96Var2.setDelegate(new bo6(this, h96Var2));
                h96Var = h96Var2;
                break;
            case 3:
                stbVar = ((e) do6Var).resourceProvider;
                h96Var = new d43(64, stbVar, context);
                break;
            case 4:
                h96Var = new fia(context, (ep9) null);
                break;
            case 5:
                h96Var = new ao6(do6Var, context);
                break;
            case 6:
                mn4 mn4Var = new mn4(context, null);
                mn4Var.setIsSingleCell(true);
                mn4Var.setViewType(9);
                mn4Var.x = false;
                h96Var = mn4Var;
                break;
            case 7:
                h96Var = new fia(context, (ep9) null);
                break;
            case 8:
                osb osbVar = new osb(context);
                osbVar.b(qf6.M0(2131751532, null), false);
                uub.X(osbVar.getTextView(), wtb.p7, null);
                h96Var = osbVar;
                break;
            case 9:
                h96Var = new grb(context);
                break;
            case 10:
                h96Var = new mn6(this.c, 8, 6, false, null);
                break;
            case 11:
                stbVar2 = ((e) do6Var).resourceProvider;
                h96Var = new grb(context, stbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new wn6(context), sye.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                uub.X(textView, wtb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (do6Var.h) {
                    i2 = 2131746586;
                } else {
                    i2 = 2131746587;
                }
                textView.setText(qf6.M0(i2, null));
                b6Var.addView(textView, sye.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                h96Var = b6Var;
                break;
        }
        return x07.h(h96Var, h96Var, -1, -2);
    }
}
