package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tk6 implements Runnable {
    public final byte a;
    public final gl6 b;

    public tk6(gl6 gl6Var, byte b) {
        this.a = b;
        this.b = gl6Var;
    }

    @Override
    public final void run() {
        em2[] em2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        gl6 gl6Var = this.b;
        switch (b) {
            case 0:
                x89 x89Var = gl6Var.H;
                ql2 ql2Var = gl6Var.f;
                byte b2 = gl6Var.i0;
                if (b2 != 3 && (em2VarArr = ql2Var.f) != null) {
                    for (int length = em2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || ql2Var.f[length].length() != 0) {
                            ql2Var.f[length].requestFocus();
                            em2 em2Var = ql2Var.f[length];
                            em2Var.setSelection(em2Var.length());
                            gl6Var.v0.M1(ql2Var.f[length]);
                        }
                    }
                }
                u89 u89Var = gl6Var.a;
                if (u89Var != null) {
                    u89Var.start();
                }
                if (b2 == 15) {
                    x89Var.getAnimatedDrawable().J(0, false, false);
                    x89Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                pl.e3(new tk6(gl6Var, (byte) 6));
                return;
            case 2:
                pj6 pj6Var = gl6Var.x;
                gl6Var.t0 = false;
                while (true) {
                    em2[] em2VarArr2 = gl6Var.f.f;
                    if (i < em2VarArr2.length) {
                        em2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (gl6Var.i0 == 15) {
                            view = gl6Var.G;
                        } else {
                            view = gl6Var.E;
                        }
                        if (pj6Var.getCurrentView() != view) {
                            pj6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                pl.e3(new tk6(gl6Var, (byte) 4));
                return;
            case 4:
                x89 x89Var2 = gl6Var.s;
                x89Var2.setAutoRepeat(true);
                u89 u89Var2 = gl6Var.R;
                u89Var2.J(0, false, false);
                u89Var2.G(1);
                x89Var2.setAnimation(u89Var2);
                x89Var2.d();
                return;
            case 5:
                try {
                    gl6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gl6Var.getContext());
                String M0 = ag6.M0(2131742297, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.a0(null, null, 2131752507, wub.l(new StringBuilder("+"), gl6Var.d, nd8.g()));
                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                qdVar.setOnDismissListener(new bl6(gl6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                u89 u89Var3 = gl6Var.S;
                u89Var3.u0 = new tk6(gl6Var, (byte) 8);
                x89 x89Var3 = gl6Var.s;
                x89Var3.setAutoRepeat(false);
                u89Var3.J(0, false, false);
                x89Var3.setAnimation(u89Var3);
                x89Var3.d();
                return;
            case 7:
                gl6Var.postDelayed(new tk6(gl6Var, (byte) 9), 150L);
                return;
            case 8:
                pl.e3(new tk6(gl6Var, (byte) 10));
                return;
            case 9:
                ql2 ql2Var2 = gl6Var.f;
                ql2Var2.e = false;
                ql2Var2.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr3 = ql2Var2.f;
                    if (i < em2VarArr3.length) {
                        em2VarArr3[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                x89 x89Var4 = gl6Var.s;
                x89Var4.setAutoRepeat(false);
                x89Var4.setAnimation(gl6Var.a);
                return;
        }
    }
}
