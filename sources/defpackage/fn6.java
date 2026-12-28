package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fn6 implements Runnable {
    public final byte a;
    public final un6 b;

    public fn6(un6 un6Var, byte b) {
        this.a = b;
        this.b = un6Var;
    }

    @Override
    public final void run() {
        hm2[] hm2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        un6 un6Var = this.b;
        switch (b) {
            case 0:
                sa9 sa9Var = un6Var.K;
                byte b2 = un6Var.l0;
                ul2 ul2Var = un6Var.f;
                po6 po6Var = un6Var.y0;
                if (po6Var.I1()) {
                    nm.x1(un6Var);
                } else if (b2 != 3 && (hm2VarArr = ul2Var.f) != null) {
                    for (int length = hm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || ul2Var.f[length].length() != 0) {
                            ul2Var.f[length].requestFocus();
                            hm2 hm2Var = ul2Var.f[length];
                            hm2Var.setSelection(hm2Var.length());
                            po6Var.d2(ul2Var.f[length]);
                        }
                    }
                }
                pa9 pa9Var = un6Var.a;
                if (pa9Var != null) {
                    pa9Var.start();
                }
                if (b2 == 15) {
                    sa9Var.getAnimatedDrawable().J(0, false, false);
                    sa9Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                nm.h3(new fn6(un6Var, (byte) 6));
                return;
            case 2:
                am6 am6Var = un6Var.x;
                un6Var.w0 = false;
                while (true) {
                    hm2[] hm2VarArr2 = un6Var.f.f;
                    if (i < hm2VarArr2.length) {
                        hm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (un6Var.l0 == 15) {
                            view = un6Var.J;
                        } else {
                            view = un6Var.H;
                        }
                        if (am6Var.getCurrentView() != view) {
                            am6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                nm.h3(new fn6(un6Var, (byte) 4));
                return;
            case 4:
                sa9 sa9Var2 = un6Var.s;
                sa9Var2.setAutoRepeat(true);
                pa9 pa9Var2 = un6Var.U;
                pa9Var2.J(0, false, false);
                pa9Var2.G(1);
                sa9Var2.setAnimation(pa9Var2);
                sa9Var2.d();
                return;
            case 5:
                try {
                    un6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(un6Var.getContext());
                String M0 = ki6.M0(2131742144, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.a0(null, null, 2131752477, emb.l(new StringBuilder("+"), un6Var.d, sf8.g()));
                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                zeVar.setOnDismissListener(new qn6(un6Var, (byte) 2));
                alertDialog$Builder.o();
                return;
            case 6:
                pa9 pa9Var3 = un6Var.V;
                pa9Var3.v0 = new fn6(un6Var, (byte) 8);
                sa9 sa9Var3 = un6Var.s;
                sa9Var3.setAutoRepeat(false);
                pa9Var3.J(0, false, false);
                sa9Var3.setAnimation(pa9Var3);
                sa9Var3.d();
                return;
            case 7:
                un6Var.postDelayed(new fn6(un6Var, (byte) 9), 150L);
                return;
            case 8:
                nm.h3(new fn6(un6Var, (byte) 10));
                return;
            case 9:
                ul2 ul2Var2 = un6Var.f;
                ul2Var2.e = false;
                ul2Var2.f[0].requestFocus();
                while (true) {
                    hm2[] hm2VarArr3 = ul2Var2.f;
                    if (i < hm2VarArr3.length) {
                        hm2VarArr3[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                sa9 sa9Var4 = un6Var.s;
                sa9Var4.setAutoRepeat(false);
                sa9Var4.setAnimation(un6Var.a);
                return;
        }
    }
}
