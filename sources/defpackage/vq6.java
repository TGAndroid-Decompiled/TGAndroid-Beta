package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class vq6 extends dg9 {
    public final Context c;
    public final wq6 d;

    public vq6(wq6 wq6Var, Context context) {
        this.d = wq6Var;
        this.c = context;
    }

    @Override
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int b = fh9Var.b();
        wq6 wq6Var = this.d;
        if (wq6Var.R != b && wq6Var.y != b) {
            if (b < wq6Var.E || b >= wq6Var.F) {
                if ((b < wq6Var.I || b >= wq6Var.J) && b != wq6Var.O) {
                    if (b >= wq6Var.V && b < wq6Var.W) {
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
        wq6 wq6Var = this.d;
        if (i == wq6Var.r) {
            return 0;
        }
        if (i != wq6Var.s && i != wq6Var.M && i != wq6Var.T && i != wq6Var.Q) {
            if (i == wq6Var.w) {
                return 2;
            }
            if (i == wq6Var.y) {
                return 3;
            }
            if (i != wq6Var.x && i != wq6Var.K && i != wq6Var.N && i != wq6Var.S && i != wq6Var.U) {
                if (i < wq6Var.E || i >= wq6Var.F) {
                    if (i >= wq6Var.I && i < wq6Var.J) {
                        return 5;
                    }
                    if (i == wq6Var.G) {
                        return 6;
                    }
                    if (i == wq6Var.L) {
                        return 7;
                    }
                    if (i == wq6Var.O) {
                        return 8;
                    }
                    if (i == wq6Var.P) {
                        return 9;
                    }
                    if (i != wq6Var.R) {
                        if (i < wq6Var.V || i >= wq6Var.W) {
                            if (i == wq6Var.H) {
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
    public final void t(defpackage.fh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq6.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ac6 ac6Var;
        ayb aybVar;
        ayb aybVar2;
        int i2;
        wq6 wq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                ac6Var = new wl5(context, 23);
                break;
            case 2:
                ac6 ac6Var2 = new ac6(this.c, wq6Var, null, true, wq6Var.h);
                ac6Var2.setPermanent(true);
                ac6Var2.setDelegate(new uq6(this, ac6Var2));
                ac6Var = ac6Var2;
                break;
            case 3:
                aybVar = ((e) wq6Var).resourceProvider;
                ac6Var = new y43(64, aybVar, context);
                break;
            case 4:
                ac6Var = new ama(context, (qs9) null);
                break;
            case 5:
                ac6Var = new tq6(wq6Var, context);
                break;
            case 6:
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(9);
                ro4Var.x = false;
                ac6Var = ro4Var;
                break;
            case 7:
                ac6Var = new ama(context, (qs9) null);
                break;
            case 8:
                wwb wwbVar = new wwb(context);
                wwbVar.b(ii6.M0(2131751534, null), false);
                gzb.X(wwbVar.getTextView(), eyb.j7, null);
                ac6Var = wwbVar;
                break;
            case 9:
                ac6Var = new ovb(context);
                break;
            case 10:
                ac6Var = new fq6(this.c, 8, 6, false, null);
                break;
            case 11:
                aybVar2 = ((e) wq6Var).resourceProvider;
                ac6Var = new ovb(context, aybVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new pq6(context), j3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                gzb.X(textView, eyb.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (wq6Var.h) {
                    i2 = 2131746514;
                } else {
                    i2 = 2131746515;
                }
                textView.setText(ii6.M0(i2, null));
                b6Var.addView(textView, j3f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                ac6Var = b6Var;
                break;
        }
        return e37.h(ac6Var, ac6Var, -1, -2);
    }
}
