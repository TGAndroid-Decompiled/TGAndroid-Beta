package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cn6 implements Runnable {
    public final byte a;
    public final pn6 b;

    public cn6(pn6 pn6Var, byte b) {
        this.a = b;
        this.b = pn6Var;
    }

    @Override
    public final void run() {
        zm2[] zm2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        pn6 pn6Var = this.b;
        switch (b) {
            case 0:
                hb9 hb9Var = pn6Var.H;
                lm2 lm2Var = pn6Var.f;
                byte b2 = pn6Var.i0;
                if (b2 != 3 && (zm2VarArr = lm2Var.f) != null) {
                    for (int length = zm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || lm2Var.f[length].length() != 0) {
                            lm2Var.f[length].requestFocus();
                            zm2 zm2Var = lm2Var.f[length];
                            zm2Var.setSelection(zm2Var.length());
                            pn6Var.v0.O1(lm2Var.f[length]);
                        }
                    }
                }
                eb9 eb9Var = pn6Var.a;
                if (eb9Var != null) {
                    eb9Var.start();
                }
                if (b2 == 15) {
                    hb9Var.getAnimatedDrawable().J(0, false, false);
                    hb9Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                bm.f3(new cn6(pn6Var, (byte) 6));
                return;
            case 2:
                xl6 xl6Var = pn6Var.x;
                pn6Var.t0 = false;
                while (true) {
                    zm2[] zm2VarArr2 = pn6Var.f.f;
                    if (i < zm2VarArr2.length) {
                        zm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (pn6Var.i0 == 15) {
                            view = pn6Var.G;
                        } else {
                            view = pn6Var.E;
                        }
                        if (xl6Var.getCurrentView() != view) {
                            xl6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                bm.f3(new cn6(pn6Var, (byte) 4));
                return;
            case 4:
                hb9 hb9Var2 = pn6Var.s;
                hb9Var2.setAutoRepeat(true);
                eb9 eb9Var2 = pn6Var.R;
                eb9Var2.J(0, false, false);
                eb9Var2.G(1);
                hb9Var2.setAnimation(eb9Var2);
                hb9Var2.d();
                return;
            case 5:
                try {
                    pn6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pn6Var.getContext());
                String M0 = ii6.M0(2131742255, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.a0(null, null, 2131752509, l4c.k(new StringBuilder("+"), pn6Var.d, wf8.g()));
                alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                deVar.setOnDismissListener(new kn6(pn6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                eb9 eb9Var3 = pn6Var.S;
                eb9Var3.u0 = new cn6(pn6Var, (byte) 8);
                hb9 hb9Var3 = pn6Var.s;
                hb9Var3.setAutoRepeat(false);
                eb9Var3.J(0, false, false);
                hb9Var3.setAnimation(eb9Var3);
                hb9Var3.d();
                return;
            case 7:
                pn6Var.postDelayed(new cn6(pn6Var, (byte) 9), 150L);
                return;
            case 8:
                bm.f3(new cn6(pn6Var, (byte) 10));
                return;
            case 9:
                lm2 lm2Var2 = pn6Var.f;
                lm2Var2.e = false;
                lm2Var2.f[0].requestFocus();
                while (true) {
                    zm2[] zm2VarArr3 = lm2Var2.f;
                    if (i < zm2VarArr3.length) {
                        zm2VarArr3[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                hb9 hb9Var4 = pn6Var.s;
                hb9Var4.setAutoRepeat(false);
                hb9Var4.setAnimation(pn6Var.a);
                return;
        }
    }
}
