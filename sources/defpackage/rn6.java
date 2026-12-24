package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rn6 implements Runnable {
    public final byte a;
    public final fo6 b;

    public rn6(fo6 fo6Var, byte b) {
        this.a = b;
        this.b = fo6Var;
    }

    @Override
    public final void run() {
        ym2[] ym2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        fo6 fo6Var = this.b;
        switch (b) {
            case 0:
                fd9 fd9Var = fo6Var.H;
                byte b2 = fo6Var.i0;
                lm2 lm2Var = fo6Var.f;
                cp6 cp6Var = fo6Var.v0;
                if (cp6Var.B1()) {
                    bm.x1(fo6Var);
                } else if (b2 != 3 && (ym2VarArr = lm2Var.f) != null) {
                    for (int length = ym2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || lm2Var.f[length].length() != 0) {
                            lm2Var.f[length].requestFocus();
                            ym2 ym2Var = lm2Var.f[length];
                            ym2Var.setSelection(ym2Var.length());
                            cp6Var.W1(lm2Var.f[length]);
                        }
                    }
                }
                cd9 cd9Var = fo6Var.a;
                if (cd9Var != null) {
                    cd9Var.start();
                }
                if (b2 == 15) {
                    fd9Var.getAnimatedDrawable().J(0, false, false);
                    fd9Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                bm.g3(new rn6(fo6Var, (byte) 6));
                return;
            case 2:
                mm6 mm6Var = fo6Var.x;
                fo6Var.t0 = false;
                while (true) {
                    ym2[] ym2VarArr2 = fo6Var.f.f;
                    if (i < ym2VarArr2.length) {
                        ym2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (fo6Var.i0 == 15) {
                            view = fo6Var.G;
                        } else {
                            view = fo6Var.E;
                        }
                        if (mm6Var.getCurrentView() != view) {
                            mm6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                bm.g3(new rn6(fo6Var, (byte) 4));
                return;
            case 4:
                fd9 fd9Var2 = fo6Var.s;
                fd9Var2.setAutoRepeat(true);
                cd9 cd9Var2 = fo6Var.R;
                cd9Var2.J(0, false, false);
                cd9Var2.G(1);
                fd9Var2.setAnimation(cd9Var2);
                fd9Var2.d();
                return;
            case 5:
                try {
                    fo6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fo6Var.getContext());
                String M0 = wi6.M0(2131742172, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.a0(null, null, 2131752509, m0c.k(new StringBuilder("+"), fo6Var.d, mh8.g()));
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                deVar.setOnDismissListener(new bo6(fo6Var, (byte) 2));
                alertDialog$Builder.o();
                return;
            case 6:
                cd9 cd9Var3 = fo6Var.S;
                cd9Var3.s0 = new rn6(fo6Var, (byte) 8);
                fd9 fd9Var3 = fo6Var.s;
                fd9Var3.setAutoRepeat(false);
                cd9Var3.J(0, false, false);
                fd9Var3.setAnimation(cd9Var3);
                fd9Var3.d();
                return;
            case 7:
                fo6Var.postDelayed(new rn6(fo6Var, (byte) 9), 150L);
                return;
            case 8:
                bm.g3(new rn6(fo6Var, (byte) 10));
                return;
            case 9:
                lm2 lm2Var2 = fo6Var.f;
                lm2Var2.e = false;
                lm2Var2.f[0].requestFocus();
                while (true) {
                    ym2[] ym2VarArr3 = lm2Var2.f;
                    if (i < ym2VarArr3.length) {
                        ym2VarArr3[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                fd9 fd9Var4 = fo6Var.s;
                fd9Var4.setAutoRepeat(false);
                fd9Var4.setAnimation(fo6Var.a);
                return;
        }
    }
}
