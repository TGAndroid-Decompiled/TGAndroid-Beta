package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class gl6 extends k99 {
    public final Context c;
    public final hl6 d;

    public gl6(hl6 hl6Var, Context context) {
        this.d = hl6Var;
        this.c = context;
    }

    @Override
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        int b = na9Var.b();
        hl6 hl6Var = this.d;
        if (hl6Var.R != b && hl6Var.y != b) {
            if (b < hl6Var.E || b >= hl6Var.F) {
                if ((b < hl6Var.I || b >= hl6Var.J) && b != hl6Var.O) {
                    if (b >= hl6Var.V && b < hl6Var.W) {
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
        hl6 hl6Var = this.d;
        if (i == hl6Var.r) {
            return 0;
        }
        if (i != hl6Var.s && i != hl6Var.M && i != hl6Var.T && i != hl6Var.Q) {
            if (i == hl6Var.w) {
                return 2;
            }
            if (i == hl6Var.y) {
                return 3;
            }
            if (i != hl6Var.x && i != hl6Var.K && i != hl6Var.N && i != hl6Var.S && i != hl6Var.U) {
                if (i < hl6Var.E || i >= hl6Var.F) {
                    if (i >= hl6Var.I && i < hl6Var.J) {
                        return 5;
                    }
                    if (i == hl6Var.G) {
                        return 6;
                    }
                    if (i == hl6Var.L) {
                        return 7;
                    }
                    if (i == hl6Var.O) {
                        return 8;
                    }
                    if (i == hl6Var.P) {
                        return 9;
                    }
                    if (i != hl6Var.R) {
                        if (i < hl6Var.V || i >= hl6Var.W) {
                            if (i == hl6Var.H) {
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
    public final void t(defpackage.na9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl6.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        l66 l66Var;
        kqb kqbVar;
        kqb kqbVar2;
        int i2;
        hl6 hl6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                l66Var = new kg5(context, 23);
                break;
            case 2:
                l66 l66Var2 = new l66(this.c, hl6Var, null, true, hl6Var.h);
                l66Var2.setPermanent(true);
                l66Var2.setDelegate(new fl6(this, l66Var2));
                l66Var = l66Var2;
                break;
            case 3:
                kqbVar = ((e) hl6Var).resourceProvider;
                l66Var = new o23(64, kqbVar, context);
                break;
            case 4:
                l66Var = new efa(context, (ck9) null);
                break;
            case 5:
                l66Var = new el6(hl6Var, context);
                break;
            case 6:
                pl4 pl4Var = new pl4(context, null);
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(9);
                pl4Var.x = false;
                l66Var = pl4Var;
                break;
            case 7:
                l66Var = new efa(context, (ck9) null);
                break;
            case 8:
                gpb gpbVar = new gpb(context);
                gpbVar.b(sc6.M0(2131751532, null), false);
                nrb.X(gpbVar.getTextView(), pqb.p7, null);
                l66Var = gpbVar;
                break;
            case 9:
                l66Var = new xnb(context);
                break;
            case 10:
                l66Var = new qk6(this.c, 8, 6, false, null);
                break;
            case 11:
                kqbVar2 = ((e) hl6Var).resourceProvider;
                l66Var = new xnb(context, kqbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new al6(context), que.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                nrb.X(textView, pqb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (hl6Var.h) {
                    i2 = 2131746591;
                } else {
                    i2 = 2131746592;
                }
                textView.setText(sc6.M0(i2, null));
                b6Var.addView(textView, que.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                l66Var = b6Var;
                break;
        }
        return uv6.h(l66Var, l66Var, -1, -2);
    }
}
