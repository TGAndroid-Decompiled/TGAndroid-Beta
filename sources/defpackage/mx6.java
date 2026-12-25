package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class mx6 extends tn9 {
    public final Context c;
    public final nx6 d;

    public mx6(nx6 nx6Var, Context context) {
        this.d = nx6Var;
        this.c = context;
    }

    @Override
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int b = vo9Var.b();
        nx6 nx6Var = this.d;
        if (nx6Var.U != b && nx6Var.y != b) {
            if (b < nx6Var.H || b >= nx6Var.I) {
                if ((b < nx6Var.L || b >= nx6Var.M) && b != nx6Var.R) {
                    if (b >= nx6Var.Y && b < nx6Var.Z) {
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
        nx6 nx6Var = this.d;
        if (i == nx6Var.r) {
            return 0;
        }
        if (i != nx6Var.s && i != nx6Var.P && i != nx6Var.W && i != nx6Var.T) {
            if (i == nx6Var.w) {
                return 2;
            }
            if (i == nx6Var.y) {
                return 3;
            }
            if (i != nx6Var.x && i != nx6Var.N && i != nx6Var.Q && i != nx6Var.V && i != nx6Var.X) {
                if (i < nx6Var.H || i >= nx6Var.I) {
                    if (i >= nx6Var.L && i < nx6Var.M) {
                        return 5;
                    }
                    if (i == nx6Var.J) {
                        return 6;
                    }
                    if (i == nx6Var.O) {
                        return 7;
                    }
                    if (i == nx6Var.R) {
                        return 8;
                    }
                    if (i == nx6Var.S) {
                        return 9;
                    }
                    if (i != nx6Var.U) {
                        if (i < nx6Var.Y || i >= nx6Var.Z) {
                            if (i == nx6Var.K) {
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
    public final void t(defpackage.vo9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mx6.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        ni6 ni6Var;
        z6c z6cVar;
        z6c z6cVar2;
        int i2;
        nx6 nx6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                ni6Var = new tr5(context, 23);
                break;
            case 2:
                ni6 ni6Var2 = new ni6(this.c, nx6Var, null, true, nx6Var.h);
                ni6Var2.setPermanent(true);
                ni6Var2.setDelegate(new lx6(this, ni6Var2));
                ni6Var = ni6Var2;
                break;
            case 3:
                z6cVar = ((e) nx6Var).resourceProvider;
                ni6Var = new e73(64, z6cVar, context);
                break;
            case 4:
                ni6Var = new qua(context, (hd9) null);
                break;
            case 5:
                ni6Var = new kx6(nx6Var, context);
                break;
            case 6:
                nt4 nt4Var = new nt4(context, null);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(9);
                nt4Var.x = false;
                ni6Var = nt4Var;
                break;
            case 7:
                ni6Var = new qua(context, (hd9) null);
                break;
            case 8:
                u5c u5cVar = new u5c(context);
                u5cVar.b(uo6.M0(2131751498, null), false);
                f8c.X(u5cVar.getTextView(), d7c.j7, null);
                ni6Var = u5cVar;
                break;
            case 9:
                ni6Var = new m4c(context);
                break;
            case 10:
                ni6Var = new ww6(8, 6, null, this.c, false);
                break;
            case 11:
                z6cVar2 = ((e) nx6Var).resourceProvider;
                ni6Var = new m4c(context, z6cVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new gx6(context), eff.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                f8c.X(textView, d7c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (nx6Var.h) {
                    i2 = 2131746436;
                } else {
                    i2 = 2131746437;
                }
                textView.setText(uo6.M0(i2, null));
                b6Var.addView(textView, eff.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                ni6Var = b6Var;
                break;
        }
        return jz6.h(ni6Var, ni6Var, -1, -2);
    }
}
