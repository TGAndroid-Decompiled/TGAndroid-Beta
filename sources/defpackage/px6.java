package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class px6 extends to9 {
    public final Context c;
    public final qx6 d;

    public px6(qx6 qx6Var, Context context) {
        this.d = qx6Var;
        this.c = context;
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int b = vp9Var.b();
        qx6 qx6Var = this.d;
        if (qx6Var.U != b && qx6Var.y != b) {
            if (b < qx6Var.H || b >= qx6Var.I) {
                if ((b < qx6Var.L || b >= qx6Var.M) && b != qx6Var.R) {
                    if (b >= qx6Var.Y && b < qx6Var.Z) {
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
        qx6 qx6Var = this.d;
        if (i == qx6Var.r) {
            return 0;
        }
        if (i != qx6Var.s && i != qx6Var.P && i != qx6Var.W && i != qx6Var.T) {
            if (i == qx6Var.w) {
                return 2;
            }
            if (i == qx6Var.y) {
                return 3;
            }
            if (i != qx6Var.x && i != qx6Var.N && i != qx6Var.Q && i != qx6Var.V && i != qx6Var.X) {
                if (i < qx6Var.H || i >= qx6Var.I) {
                    if (i >= qx6Var.L && i < qx6Var.M) {
                        return 5;
                    }
                    if (i == qx6Var.J) {
                        return 6;
                    }
                    if (i == qx6Var.O) {
                        return 7;
                    }
                    if (i == qx6Var.R) {
                        return 8;
                    }
                    if (i == qx6Var.S) {
                        return 9;
                    }
                    if (i != qx6Var.U) {
                        if (i < qx6Var.Y || i >= qx6Var.Z) {
                            if (i == qx6Var.K) {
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
    public final void t(defpackage.vp9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.px6.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        pi6 pi6Var;
        h8c h8cVar;
        h8c h8cVar2;
        int i2;
        qx6 qx6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                pi6Var = new xr5(context, 23);
                break;
            case 2:
                pi6 pi6Var2 = new pi6(this.c, qx6Var, null, true, qx6Var.h);
                pi6Var2.setPermanent(true);
                pi6Var2.setDelegate(new ox6(this, pi6Var2));
                pi6Var = pi6Var2;
                break;
            case 3:
                h8cVar = ((e) qx6Var).resourceProvider;
                pi6Var = new g73(64, h8cVar, context);
                break;
            case 4:
                pi6Var = new qva(context, (dg9) null);
                break;
            case 5:
                pi6Var = new nx6(qx6Var, context);
                break;
            case 6:
                pt4 pt4Var = new pt4(context, null);
                pt4Var.setIsSingleCell(true);
                pt4Var.setViewType(9);
                pt4Var.x = false;
                pi6Var = pt4Var;
                break;
            case 7:
                pi6Var = new qva(context, (dg9) null);
                break;
            case 8:
                b7c b7cVar = new b7c(context);
                b7cVar.b(xo6.M0(2131751498, null), false);
                n9c.X(b7cVar.getTextView(), l8c.j7, null);
                pi6Var = b7cVar;
                break;
            case 9:
                pi6Var = new s5c(context);
                break;
            case 10:
                pi6Var = new yw6(8, 6, null, this.c, false);
                break;
            case 11:
                h8cVar2 = ((e) qx6Var).resourceProvider;
                pi6Var = new s5c(context, h8cVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new ix6(context), mgf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                n9c.X(textView, l8c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (qx6Var.h) {
                    i2 = 2131746433;
                } else {
                    i2 = 2131746434;
                }
                textView.setText(xo6.M0(i2, null));
                b6Var.addView(textView, mgf.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                pi6Var = b6Var;
                break;
        }
        return yz6.g(pi6Var, pi6Var, -1, -2);
    }
}
