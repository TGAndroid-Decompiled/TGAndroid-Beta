package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class sq6 extends zf9 {
    public final Context c;
    public final tq6 d;

    public sq6(tq6 tq6Var, Context context) {
        this.d = tq6Var;
        this.c = context;
    }

    @Override
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int b = bh9Var.b();
        tq6 tq6Var = this.d;
        if (tq6Var.R != b && tq6Var.y != b) {
            if (b < tq6Var.E || b >= tq6Var.F) {
                if ((b < tq6Var.I || b >= tq6Var.J) && b != tq6Var.O) {
                    if (b >= tq6Var.V && b < tq6Var.W) {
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
        tq6 tq6Var = this.d;
        if (i == tq6Var.r) {
            return 0;
        }
        if (i != tq6Var.s && i != tq6Var.M && i != tq6Var.T && i != tq6Var.Q) {
            if (i == tq6Var.w) {
                return 2;
            }
            if (i == tq6Var.y) {
                return 3;
            }
            if (i != tq6Var.x && i != tq6Var.K && i != tq6Var.N && i != tq6Var.S && i != tq6Var.U) {
                if (i < tq6Var.E || i >= tq6Var.F) {
                    if (i >= tq6Var.I && i < tq6Var.J) {
                        return 5;
                    }
                    if (i == tq6Var.G) {
                        return 6;
                    }
                    if (i == tq6Var.L) {
                        return 7;
                    }
                    if (i == tq6Var.O) {
                        return 8;
                    }
                    if (i == tq6Var.P) {
                        return 9;
                    }
                    if (i != tq6Var.R) {
                        if (i < tq6Var.V || i >= tq6Var.W) {
                            if (i == tq6Var.H) {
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
    public final void t(defpackage.bh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq6.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        xb6 xb6Var;
        rxb rxbVar;
        rxb rxbVar2;
        int i2;
        tq6 tq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                xb6Var = new tl5(context, 23);
                break;
            case 2:
                xb6 xb6Var2 = new xb6(this.c, tq6Var, null, true, tq6Var.h);
                xb6Var2.setPermanent(true);
                xb6Var2.setDelegate(new rq6(this, xb6Var2));
                xb6Var = xb6Var2;
                break;
            case 3:
                rxbVar = ((e) tq6Var).resourceProvider;
                xb6Var = new y43(64, rxbVar, context);
                break;
            case 4:
                xb6Var = new wla(context, (ms9) null);
                break;
            case 5:
                xb6Var = new qq6(tq6Var, context);
                break;
            case 6:
                oo4 oo4Var = new oo4(context, null);
                oo4Var.setIsSingleCell(true);
                oo4Var.setViewType(9);
                oo4Var.x = false;
                xb6Var = oo4Var;
                break;
            case 7:
                xb6Var = new wla(context, (ms9) null);
                break;
            case 8:
                nwb nwbVar = new nwb(context);
                nwbVar.b(fi6.M0(2131751534, null), false);
                xyb.X(nwbVar.getTextView(), vxb.j7, null);
                xb6Var = nwbVar;
                break;
            case 9:
                xb6Var = new fvb(context);
                break;
            case 10:
                xb6Var = new cq6(this.c, 8, 6, false, null);
                break;
            case 11:
                rxbVar2 = ((e) tq6Var).resourceProvider;
                xb6Var = new fvb(context, rxbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new mq6(context), x2f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                xyb.X(textView, vxb.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (tq6Var.h) {
                    i2 = 2131746514;
                } else {
                    i2 = 2131746515;
                }
                textView.setText(fi6.M0(i2, null));
                b6Var.addView(textView, x2f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                xb6Var = b6Var;
                break;
        }
        return a37.h(xb6Var, xb6Var, -1, -2);
    }
}
