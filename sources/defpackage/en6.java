package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class en6 implements Runnable {
    public final byte a;
    public final rn6 b;

    public en6(rn6 rn6Var, byte b) {
        this.a = b;
        this.b = rn6Var;
    }

    @Override
    public final void run() {
        zm2[] zm2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        rn6 rn6Var = this.b;
        switch (b) {
            case 0:
                jb9 jb9Var = rn6Var.H;
                lm2 lm2Var = rn6Var.f;
                byte b2 = rn6Var.i0;
                if (b2 != 3 && (zm2VarArr = lm2Var.f) != null) {
                    for (int length = zm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || lm2Var.f[length].length() != 0) {
                            lm2Var.f[length].requestFocus();
                            zm2 zm2Var = lm2Var.f[length];
                            zm2Var.setSelection(zm2Var.length());
                            rn6Var.v0.O1(lm2Var.f[length]);
                        }
                    }
                }
                gb9 gb9Var = rn6Var.a;
                if (gb9Var != null) {
                    gb9Var.start();
                }
                if (b2 == 15) {
                    jb9Var.getAnimatedDrawable().J(0, false, false);
                    jb9Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                bm.f3(new en6(rn6Var, (byte) 6));
                return;
            case 2:
                zl6 zl6Var = rn6Var.x;
                rn6Var.t0 = false;
                while (true) {
                    zm2[] zm2VarArr2 = rn6Var.f.f;
                    if (i < zm2VarArr2.length) {
                        zm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (rn6Var.i0 == 15) {
                            view = rn6Var.G;
                        } else {
                            view = rn6Var.E;
                        }
                        if (zl6Var.getCurrentView() != view) {
                            zl6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                bm.f3(new en6(rn6Var, (byte) 4));
                return;
            case 4:
                jb9 jb9Var2 = rn6Var.s;
                jb9Var2.setAutoRepeat(true);
                gb9 gb9Var2 = rn6Var.R;
                gb9Var2.J(0, false, false);
                gb9Var2.G(1);
                jb9Var2.setAnimation(gb9Var2);
                jb9Var2.d();
                return;
            case 5:
                try {
                    rn6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rn6Var.getContext());
                String M0 = ki6.M0(2131742255, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.a0(null, null, 2131752509, n4c.k(new StringBuilder("+"), rn6Var.d, yf8.g()));
                alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                deVar.setOnDismissListener(new mn6(rn6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                gb9 gb9Var3 = rn6Var.S;
                gb9Var3.u0 = new en6(rn6Var, (byte) 8);
                jb9 jb9Var3 = rn6Var.s;
                jb9Var3.setAutoRepeat(false);
                gb9Var3.J(0, false, false);
                jb9Var3.setAnimation(gb9Var3);
                jb9Var3.d();
                return;
            case 7:
                rn6Var.postDelayed(new en6(rn6Var, (byte) 9), 150L);
                return;
            case 8:
                bm.f3(new en6(rn6Var, (byte) 10));
                return;
            case 9:
                lm2 lm2Var2 = rn6Var.f;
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
                jb9 jb9Var4 = rn6Var.s;
                jb9Var4.setAutoRepeat(false);
                jb9Var4.setAnimation(rn6Var.a);
                return;
        }
    }
}
