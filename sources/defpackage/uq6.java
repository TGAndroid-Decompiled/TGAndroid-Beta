package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class uq6 extends cg9 {
    public final Context c;
    public final vq6 d;

    public uq6(vq6 vq6Var, Context context) {
        this.d = vq6Var;
        this.c = context;
    }

    @Override
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int b = eh9Var.b();
        vq6 vq6Var = this.d;
        if (vq6Var.R != b && vq6Var.y != b) {
            if (b < vq6Var.E || b >= vq6Var.F) {
                if ((b < vq6Var.I || b >= vq6Var.J) && b != vq6Var.O) {
                    if (b >= vq6Var.V && b < vq6Var.W) {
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
        vq6 vq6Var = this.d;
        if (i == vq6Var.r) {
            return 0;
        }
        if (i != vq6Var.s && i != vq6Var.M && i != vq6Var.T && i != vq6Var.Q) {
            if (i == vq6Var.w) {
                return 2;
            }
            if (i == vq6Var.y) {
                return 3;
            }
            if (i != vq6Var.x && i != vq6Var.K && i != vq6Var.N && i != vq6Var.S && i != vq6Var.U) {
                if (i < vq6Var.E || i >= vq6Var.F) {
                    if (i >= vq6Var.I && i < vq6Var.J) {
                        return 5;
                    }
                    if (i == vq6Var.G) {
                        return 6;
                    }
                    if (i == vq6Var.L) {
                        return 7;
                    }
                    if (i == vq6Var.O) {
                        return 8;
                    }
                    if (i == vq6Var.P) {
                        return 9;
                    }
                    if (i != vq6Var.R) {
                        if (i < vq6Var.V || i >= vq6Var.W) {
                            if (i == vq6Var.H) {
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
    public final void t(defpackage.eh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq6.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        zb6 zb6Var;
        yxb yxbVar;
        yxb yxbVar2;
        int i2;
        vq6 vq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                zb6Var = new vl5(context, 23);
                break;
            case 2:
                zb6 zb6Var2 = new zb6(this.c, vq6Var, null, true, vq6Var.h);
                zb6Var2.setPermanent(true);
                zb6Var2.setDelegate(new tq6(this, zb6Var2));
                zb6Var = zb6Var2;
                break;
            case 3:
                yxbVar = ((e) vq6Var).resourceProvider;
                zb6Var = new y43(64, yxbVar, context);
                break;
            case 4:
                zb6Var = new zla(context, (ps9) null);
                break;
            case 5:
                zb6Var = new sq6(vq6Var, context);
                break;
            case 6:
                qo4 qo4Var = new qo4(context, null);
                qo4Var.setIsSingleCell(true);
                qo4Var.setViewType(9);
                qo4Var.x = false;
                zb6Var = qo4Var;
                break;
            case 7:
                zb6Var = new zla(context, (ps9) null);
                break;
            case 8:
                uwb uwbVar = new uwb(context);
                uwbVar.b(hi6.M0(2131751534, null), false);
                ezb.X(uwbVar.getTextView(), cyb.j7, null);
                zb6Var = uwbVar;
                break;
            case 9:
                zb6Var = new mvb(context);
                break;
            case 10:
                zb6Var = new eq6(this.c, 8, 6, false, null);
                break;
            case 11:
                yxbVar2 = ((e) vq6Var).resourceProvider;
                zb6Var = new mvb(context, yxbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new oq6(context), h3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                ezb.X(textView, cyb.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (vq6Var.h) {
                    i2 = 2131746514;
                } else {
                    i2 = 2131746515;
                }
                textView.setText(hi6.M0(i2, null));
                b6Var.addView(textView, h3f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                zb6Var = b6Var;
                break;
        }
        return d37.h(zb6Var, zb6Var, -1, -2);
    }
}
