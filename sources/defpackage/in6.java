package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class in6 extends sb9 {
    public final Context c;
    public final jn6 d;

    public in6(jn6 jn6Var, Context context) {
        this.d = jn6Var;
        this.c = context;
    }

    @Override
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int b = yc9Var.b();
        jn6 jn6Var = this.d;
        if (jn6Var.R != b && jn6Var.y != b) {
            if (b < jn6Var.E || b >= jn6Var.F) {
                if ((b < jn6Var.I || b >= jn6Var.J) && b != jn6Var.O) {
                    if (b >= jn6Var.V && b < jn6Var.W) {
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
        jn6 jn6Var = this.d;
        if (i == jn6Var.r) {
            return 0;
        }
        if (i != jn6Var.s && i != jn6Var.M && i != jn6Var.T && i != jn6Var.Q) {
            if (i == jn6Var.w) {
                return 2;
            }
            if (i == jn6Var.y) {
                return 3;
            }
            if (i != jn6Var.x && i != jn6Var.K && i != jn6Var.N && i != jn6Var.S && i != jn6Var.U) {
                if (i < jn6Var.E || i >= jn6Var.F) {
                    if (i >= jn6Var.I && i < jn6Var.J) {
                        return 5;
                    }
                    if (i == jn6Var.G) {
                        return 6;
                    }
                    if (i == jn6Var.L) {
                        return 7;
                    }
                    if (i == jn6Var.O) {
                        return 8;
                    }
                    if (i == jn6Var.P) {
                        return 9;
                    }
                    if (i != jn6Var.R) {
                        if (i < jn6Var.V || i >= jn6Var.W) {
                            if (i == jn6Var.H) {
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
    public final void t(defpackage.yc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in6.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        m86 m86Var;
        ysb ysbVar;
        ysb ysbVar2;
        int i2;
        jn6 jn6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                m86Var = new mi5(context, 23);
                break;
            case 2:
                m86 m86Var2 = new m86(this.c, jn6Var, null, true, jn6Var.h);
                m86Var2.setPermanent(true);
                m86Var2.setDelegate(new hn6(this, m86Var2));
                m86Var = m86Var2;
                break;
            case 3:
                ysbVar = ((e) jn6Var).resourceProvider;
                m86Var = new j33(64, ysbVar, context);
                break;
            case 4:
                m86Var = new oha(context, (mm9) null);
                break;
            case 5:
                m86Var = new gn6(jn6Var, context);
                break;
            case 6:
                sm4 sm4Var = new sm4(context, null);
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(9);
                sm4Var.x = false;
                m86Var = sm4Var;
                break;
            case 7:
                m86Var = new oha(context, (mm9) null);
                break;
            case 8:
                trb trbVar = new trb(context);
                trbVar.b(ve6.M0(2131751532, null), false);
                aub.X(trbVar.getTextView(), ctb.p7, null);
                m86Var = trbVar;
                break;
            case 9:
                m86Var = new lqb(context);
                break;
            case 10:
                m86Var = new sm6(this.c, 8, 6, false, null);
                break;
            case 11:
                ysbVar2 = ((e) jn6Var).resourceProvider;
                m86Var = new lqb(context, ysbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new cn6(context), uxe.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                aub.X(textView, ctb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (jn6Var.h) {
                    i2 = 2131746591;
                } else {
                    i2 = 2131746592;
                }
                textView.setText(ve6.M0(i2, null));
                b6Var.addView(textView, uxe.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                m86Var = b6Var;
                break;
        }
        return sw6.h(m86Var, m86Var, -1, -2);
    }
}
