package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hk6 implements Runnable {
    public final byte a;
    public final uk6 b;

    public hk6(uk6 uk6Var, byte b) {
        this.a = b;
        this.b = uk6Var;
    }

    @Override
    public final void run() {
        em2[] em2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        uk6 uk6Var = this.b;
        switch (b) {
            case 0:
                n79 n79Var = uk6Var.H;
                ql2 ql2Var = uk6Var.f;
                byte b2 = uk6Var.i0;
                if (b2 != 3 && (em2VarArr = ql2Var.f) != null) {
                    for (int length = em2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || ql2Var.f[length].length() != 0) {
                            ql2Var.f[length].requestFocus();
                            em2 em2Var = ql2Var.f[length];
                            em2Var.setSelection(em2Var.length());
                            uk6Var.v0.M1(ql2Var.f[length]);
                        }
                    }
                }
                k79 k79Var = uk6Var.a;
                if (k79Var != null) {
                    k79Var.start();
                }
                if (b2 == 15) {
                    n79Var.getAnimatedDrawable().J(0, false, false);
                    n79Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                ol.d3(new hk6(uk6Var, (byte) 6));
                return;
            case 2:
                dj6 dj6Var = uk6Var.x;
                uk6Var.t0 = false;
                while (true) {
                    em2[] em2VarArr2 = uk6Var.f.f;
                    if (i < em2VarArr2.length) {
                        em2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (uk6Var.i0 == 15) {
                            view = uk6Var.G;
                        } else {
                            view = uk6Var.E;
                        }
                        if (dj6Var.getCurrentView() != view) {
                            dj6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                ol.d3(new hk6(uk6Var, (byte) 4));
                return;
            case 4:
                n79 n79Var2 = uk6Var.s;
                n79Var2.setAutoRepeat(true);
                k79 k79Var2 = uk6Var.R;
                k79Var2.J(0, false, false);
                k79Var2.G(1);
                n79Var2.setAnimation(k79Var2);
                n79Var2.d();
                return;
            case 5:
                try {
                    uk6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uk6Var.getContext());
                String M0 = of6.M0(2131742342, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.a0(null, null, 2131752507, ttb.k(new StringBuilder("+"), uk6Var.d, ec8.g()));
                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                pdVar.setOnDismissListener(new pk6(uk6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                k79 k79Var3 = uk6Var.S;
                k79Var3.u0 = new hk6(uk6Var, (byte) 8);
                n79 n79Var3 = uk6Var.s;
                n79Var3.setAutoRepeat(false);
                k79Var3.J(0, false, false);
                n79Var3.setAnimation(k79Var3);
                n79Var3.d();
                return;
            case 7:
                uk6Var.postDelayed(new hk6(uk6Var, (byte) 9), 150L);
                return;
            case 8:
                ol.d3(new hk6(uk6Var, (byte) 10));
                return;
            case 9:
                ql2 ql2Var2 = uk6Var.f;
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
                n79 n79Var4 = uk6Var.s;
                n79Var4.setAutoRepeat(false);
                n79Var4.setAnimation(uk6Var.a);
                return;
        }
    }
}
