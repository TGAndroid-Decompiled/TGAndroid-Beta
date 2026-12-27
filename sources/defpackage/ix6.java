package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ix6 extends no9 {
    public final Context c;
    public final jx6 d;

    public ix6(jx6 jx6Var, Context context) {
        this.d = jx6Var;
        this.c = context;
    }

    @Override
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int b = pp9Var.b();
        jx6 jx6Var = this.d;
        if (jx6Var.U != b && jx6Var.y != b) {
            if (b < jx6Var.H || b >= jx6Var.I) {
                if ((b < jx6Var.L || b >= jx6Var.M) && b != jx6Var.R) {
                    if (b >= jx6Var.Y && b < jx6Var.Z) {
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
        return this.d.b0;
    }

    @Override
    public final int d(int i) {
        jx6 jx6Var = this.d;
        if (i == jx6Var.r) {
            return 0;
        }
        if (i != jx6Var.s && i != jx6Var.P && i != jx6Var.W && i != jx6Var.T) {
            if (i == jx6Var.w) {
                return 2;
            }
            if (i == jx6Var.y) {
                return 3;
            }
            if (i != jx6Var.x && i != jx6Var.N && i != jx6Var.Q && i != jx6Var.V && i != jx6Var.X) {
                if (i < jx6Var.H || i >= jx6Var.I) {
                    if (i >= jx6Var.L && i < jx6Var.M) {
                        return 5;
                    }
                    if (i == jx6Var.J) {
                        return 6;
                    }
                    if (i == jx6Var.O) {
                        return 7;
                    }
                    if (i == jx6Var.R) {
                        return 8;
                    }
                    if (i == jx6Var.S) {
                        return 9;
                    }
                    if (i != jx6Var.U) {
                        if (i < jx6Var.Y || i >= jx6Var.Z) {
                            if (i == jx6Var.K) {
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
    public final void t(defpackage.pp9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix6.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        ji6 ji6Var;
        krd krdVar;
        krd krdVar2;
        int i2;
        jx6 jx6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                ji6Var = new or5(context, 23);
                break;
            case 2:
                ji6 ji6Var2 = new ji6(this.c, jx6Var, null, true, jx6Var.h);
                ji6Var2.setPermanent(true);
                ji6Var2.setDelegate(new hx6(this, ji6Var2));
                ji6Var = ji6Var2;
                break;
            case 3:
                krdVar = ((e) jx6Var).resourceProvider;
                ji6Var = new y63(64, krdVar, context);
                break;
            case 4:
                ji6Var = new iva(context, (de9) null);
                break;
            case 5:
                ji6Var = new gx6(jx6Var, context);
                break;
            case 6:
                it4 it4Var = new it4(context, null);
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(9);
                it4Var.x = false;
                ji6Var = it4Var;
                break;
            case 7:
                ji6Var = new iva(context, (de9) null);
                break;
            case 8:
                fqd fqdVar = new fqd(context);
                fqdVar.b(qo6.M0(2131751498, null), false);
                qsd.X(fqdVar.getTextView(), ord.j7, null);
                ji6Var = fqdVar;
                break;
            case 9:
                ji6Var = new xod(context);
                break;
            case 10:
                ji6Var = new sw6(8, 6, null, this.c, false);
                break;
            case 11:
                krdVar2 = ((e) jx6Var).resourceProvider;
                ji6Var = new xod(context, krdVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 21);
                b6Var.addView(new cx6(context), tzg.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                qsd.X(textView, ord.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (jx6Var.h) {
                    i2 = 2131746436;
                } else {
                    i2 = 2131746437;
                }
                textView.setText(qo6.M0(i2, null));
                b6Var.addView(textView, tzg.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                ji6Var = b6Var;
                break;
        }
        return qz6.h(ji6Var, ji6Var, -1, -2);
    }
}
