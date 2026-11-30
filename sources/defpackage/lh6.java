package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lh6 implements Runnable {
    public final byte a;
    public final yh6 b;

    public lh6(yh6 yh6Var, byte b) {
        this.a = b;
        this.b = yh6Var;
    }

    @Override
    public final void run() {
        xk2[] xk2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        yh6 yh6Var = this.b;
        switch (b) {
            case 0:
                m49 m49Var = yh6Var.H;
                jk2 jk2Var = yh6Var.f;
                byte b2 = yh6Var.i0;
                if (b2 != 3 && (xk2VarArr = jk2Var.f) != null) {
                    for (int length = xk2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || jk2Var.f[length].length() != 0) {
                            jk2Var.f[length].requestFocus();
                            xk2 xk2Var = jk2Var.f[length];
                            xk2Var.setSelection(xk2Var.length());
                            yh6Var.v0.L1(jk2Var.f[length]);
                        }
                    }
                }
                j49 j49Var = yh6Var.a;
                if (j49Var != null) {
                    j49Var.start();
                }
                if (b2 == 15) {
                    m49Var.getAnimatedDrawable().I(0, false, false);
                    m49Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                gl.d3(new lh6(yh6Var, (byte) 6));
                return;
            case 2:
                hg6 hg6Var = yh6Var.x;
                yh6Var.t0 = false;
                while (true) {
                    xk2[] xk2VarArr2 = yh6Var.f.f;
                    if (i < xk2VarArr2.length) {
                        xk2VarArr2[i].A(0.0f);
                        i++;
                    } else {
                        if (yh6Var.i0 == 15) {
                            view = yh6Var.G;
                        } else {
                            view = yh6Var.E;
                        }
                        if (hg6Var.getCurrentView() != view) {
                            hg6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                gl.d3(new lh6(yh6Var, (byte) 4));
                return;
            case 4:
                m49 m49Var2 = yh6Var.s;
                m49Var2.setAutoRepeat(true);
                j49 j49Var2 = yh6Var.R;
                j49Var2.I(0, false, false);
                j49Var2.F(1);
                m49Var2.setAnimation(j49Var2);
                m49Var2.d();
                return;
            case 5:
                try {
                    yh6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh6Var.getContext());
                String M0 = sc6.M0(2131742421, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.a0(null, null, 2131752507, mqb.k(new StringBuilder("+"), yh6Var.d, d98.f()));
                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                hdVar.setOnDismissListener(new th6(yh6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                j49 j49Var3 = yh6Var.S;
                j49Var3.u0 = new lh6(yh6Var, (byte) 8);
                m49 m49Var3 = yh6Var.s;
                m49Var3.setAutoRepeat(false);
                j49Var3.I(0, false, false);
                m49Var3.setAnimation(j49Var3);
                m49Var3.d();
                return;
            case 7:
                yh6Var.postDelayed(new lh6(yh6Var, (byte) 9), 150L);
                return;
            case 8:
                gl.d3(new lh6(yh6Var, (byte) 10));
                return;
            case 9:
                jk2 jk2Var2 = yh6Var.f;
                jk2Var2.e = false;
                jk2Var2.f[0].requestFocus();
                while (true) {
                    xk2[] xk2VarArr3 = jk2Var2.f;
                    if (i < xk2VarArr3.length) {
                        xk2VarArr3[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                m49 m49Var4 = yh6Var.s;
                m49Var4.setAutoRepeat(false);
                m49Var4.setAnimation(yh6Var.a);
                return;
        }
    }
}
