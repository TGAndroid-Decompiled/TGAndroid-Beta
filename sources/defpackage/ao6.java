package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ao6 extends kc9 {
    public final Context c;
    public final bo6 d;

    public ao6(bo6 bo6Var, Context context) {
        this.d = bo6Var;
        this.c = context;
    }

    @Override
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override
    public final boolean D(od9 od9Var) {
        int b = od9Var.b();
        bo6 bo6Var = this.d;
        if (bo6Var.R != b && bo6Var.y != b) {
            if (b < bo6Var.E || b >= bo6Var.F) {
                if ((b < bo6Var.I || b >= bo6Var.J) && b != bo6Var.O) {
                    if (b >= bo6Var.V && b < bo6Var.W) {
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
        bo6 bo6Var = this.d;
        if (i == bo6Var.r) {
            return 0;
        }
        if (i != bo6Var.s && i != bo6Var.M && i != bo6Var.T && i != bo6Var.Q) {
            if (i == bo6Var.w) {
                return 2;
            }
            if (i == bo6Var.y) {
                return 3;
            }
            if (i != bo6Var.x && i != bo6Var.K && i != bo6Var.N && i != bo6Var.S && i != bo6Var.U) {
                if (i < bo6Var.E || i >= bo6Var.F) {
                    if (i >= bo6Var.I && i < bo6Var.J) {
                        return 5;
                    }
                    if (i == bo6Var.G) {
                        return 6;
                    }
                    if (i == bo6Var.L) {
                        return 7;
                    }
                    if (i == bo6Var.O) {
                        return 8;
                    }
                    if (i == bo6Var.P) {
                        return 9;
                    }
                    if (i != bo6Var.R) {
                        if (i < bo6Var.V || i >= bo6Var.W) {
                            if (i == bo6Var.H) {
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
    public final void t(defpackage.od9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao6.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        f96 f96Var;
        rtb rtbVar;
        rtb rtbVar2;
        int i2;
        bo6 bo6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                f96Var = new fj5(context, 23);
                break;
            case 2:
                f96 f96Var2 = new f96(this.c, bo6Var, null, true, bo6Var.h);
                f96Var2.setPermanent(true);
                f96Var2.setDelegate(new zn6(this, f96Var2));
                f96Var = f96Var2;
                break;
            case 3:
                rtbVar = ((e) bo6Var).resourceProvider;
                f96Var = new c43(64, rtbVar, context);
                break;
            case 4:
                f96Var = new eia(context, (cn9) null);
                break;
            case 5:
                f96Var = new yn6(bo6Var, context);
                break;
            case 6:
                kn4 kn4Var = new kn4(context, null);
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(9);
                kn4Var.x = false;
                f96Var = kn4Var;
                break;
            case 7:
                f96Var = new eia(context, (cn9) null);
                break;
            case 8:
                nsb nsbVar = new nsb(context);
                nsbVar.b(of6.M0(2131751532, null), false);
                uub.X(nsbVar.getTextView(), wtb.p7, null);
                f96Var = nsbVar;
                break;
            case 9:
                f96Var = new frb(context);
                break;
            case 10:
                f96Var = new kn6(this.c, 8, 6, false, null);
                break;
            case 11:
                rtbVar2 = ((e) bo6Var).resourceProvider;
                f96Var = new frb(context, rtbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new un6(context), sye.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                uub.X(textView, wtb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (bo6Var.h) {
                    i2 = 2131746586;
                } else {
                    i2 = 2131746587;
                }
                textView.setText(of6.M0(i2, null));
                b6Var.addView(textView, sye.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                f96Var = b6Var;
                break;
        }
        return my6.h(f96Var, f96Var, -1, -2);
    }
}
