package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ew6 extends an9 {
    public final Context c;
    public final fw6 d;

    public ew6(fw6 fw6Var, Context context) {
        this.d = fw6Var;
        this.c = context;
    }

    @Override
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        int b = co9Var.b();
        fw6 fw6Var = this.d;
        if (fw6Var.U != b && fw6Var.y != b) {
            if (b < fw6Var.H || b >= fw6Var.I) {
                if ((b < fw6Var.L || b >= fw6Var.M) && b != fw6Var.R) {
                    if (b >= fw6Var.Y && b < fw6Var.Z) {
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
        fw6 fw6Var = this.d;
        if (i == fw6Var.r) {
            return 0;
        }
        if (i != fw6Var.s && i != fw6Var.P && i != fw6Var.W && i != fw6Var.T) {
            if (i == fw6Var.w) {
                return 2;
            }
            if (i == fw6Var.y) {
                return 3;
            }
            if (i != fw6Var.x && i != fw6Var.N && i != fw6Var.Q && i != fw6Var.V && i != fw6Var.X) {
                if (i < fw6Var.H || i >= fw6Var.I) {
                    if (i >= fw6Var.L && i < fw6Var.M) {
                        return 5;
                    }
                    if (i == fw6Var.J) {
                        return 6;
                    }
                    if (i == fw6Var.O) {
                        return 7;
                    }
                    if (i == fw6Var.R) {
                        return 8;
                    }
                    if (i == fw6Var.S) {
                        return 9;
                    }
                    if (i != fw6Var.U) {
                        if (i < fw6Var.Y || i >= fw6Var.Z) {
                            if (i == fw6Var.K) {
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
    public final void t(defpackage.co9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew6.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        gh6 gh6Var;
        f6c f6cVar;
        f6c f6cVar2;
        int i2;
        fw6 fw6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                gh6Var = new qq5(context, 23);
                break;
            case 2:
                gh6 gh6Var2 = new gh6(this.c, fw6Var, null, true, fw6Var.h);
                gh6Var2.setPermanent(true);
                gh6Var2.setDelegate(new dw6(this, gh6Var2));
                gh6Var = gh6Var2;
                break;
            case 3:
                f6cVar = ((e) fw6Var).resourceProvider;
                gh6Var = new c63(64, f6cVar, context);
                break;
            case 4:
                gh6Var = new aua(context, (le9) null);
                break;
            case 5:
                gh6Var = new cw6(fw6Var, context);
                break;
            case 6:
                js4 js4Var = new js4(context, null);
                js4Var.setIsSingleCell(true);
                js4Var.setViewType(9);
                js4Var.x = false;
                gh6Var = js4Var;
                break;
            case 7:
                gh6Var = new aua(context, (le9) null);
                break;
            case 8:
                z4c z4cVar = new z4c(context);
                z4cVar.b(on6.M0(2131751534, null), false);
                m7c.X(z4cVar.getTextView(), j6c.j7, null);
                gh6Var = z4cVar;
                break;
            case 9:
                gh6Var = new r3c(context);
                break;
            case 10:
                gh6Var = new ov6(this.c, 8, 6, false, null);
                break;
            case 11:
                f6cVar2 = ((e) fw6Var).resourceProvider;
                gh6Var = new r3c(context, f6cVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new yv6(context), zdf.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                m7c.X(textView, j6c.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (fw6Var.h) {
                    i2 = 2131746478;
                } else {
                    i2 = 2131746479;
                }
                textView.setText(on6.M0(i2, null));
                b6Var.addView(textView, zdf.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                gh6Var = b6Var;
                break;
        }
        return ny6.g(gh6Var, gh6Var, -1, -2);
    }
}
