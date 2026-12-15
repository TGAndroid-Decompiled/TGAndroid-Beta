package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bn6 implements Runnable {
    public final byte a;
    public final on6 b;

    public bn6(on6 on6Var, byte b) {
        this.a = b;
        this.b = on6Var;
    }

    @Override
    public final void run() {
        zm2[] zm2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                gb9 gb9Var = on6Var.H;
                lm2 lm2Var = on6Var.f;
                byte b2 = on6Var.i0;
                if (b2 != 3 && (zm2VarArr = lm2Var.f) != null) {
                    for (int length = zm2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || lm2Var.f[length].length() != 0) {
                            lm2Var.f[length].requestFocus();
                            zm2 zm2Var = lm2Var.f[length];
                            zm2Var.setSelection(zm2Var.length());
                            on6Var.v0.O1(lm2Var.f[length]);
                        }
                    }
                }
                db9 db9Var = on6Var.a;
                if (db9Var != null) {
                    db9Var.start();
                }
                if (b2 == 15) {
                    gb9Var.getAnimatedDrawable().J(0, false, false);
                    gb9Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                bm.f3(new bn6(on6Var, (byte) 6));
                return;
            case 2:
                wl6 wl6Var = on6Var.x;
                on6Var.t0 = false;
                while (true) {
                    zm2[] zm2VarArr2 = on6Var.f.f;
                    if (i < zm2VarArr2.length) {
                        zm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (on6Var.i0 == 15) {
                            view = on6Var.G;
                        } else {
                            view = on6Var.E;
                        }
                        if (wl6Var.getCurrentView() != view) {
                            wl6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                bm.f3(new bn6(on6Var, (byte) 4));
                return;
            case 4:
                gb9 gb9Var2 = on6Var.s;
                gb9Var2.setAutoRepeat(true);
                db9 db9Var2 = on6Var.R;
                db9Var2.J(0, false, false);
                db9Var2.G(1);
                gb9Var2.setAnimation(db9Var2);
                gb9Var2.d();
                return;
            case 5:
                try {
                    on6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(on6Var.getContext());
                String M0 = hi6.M0(2131742255, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.a0(null, null, 2131752509, j4c.k(new StringBuilder("+"), on6Var.d, vf8.g()));
                alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                deVar.setOnDismissListener(new jn6(on6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                db9 db9Var3 = on6Var.S;
                db9Var3.u0 = new bn6(on6Var, (byte) 8);
                gb9 gb9Var3 = on6Var.s;
                gb9Var3.setAutoRepeat(false);
                db9Var3.J(0, false, false);
                gb9Var3.setAnimation(db9Var3);
                gb9Var3.d();
                return;
            case 7:
                on6Var.postDelayed(new bn6(on6Var, (byte) 9), 150L);
                return;
            case 8:
                bm.f3(new bn6(on6Var, (byte) 10));
                return;
            case 9:
                lm2 lm2Var2 = on6Var.f;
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
                gb9 gb9Var4 = on6Var.s;
                gb9Var4.setAutoRepeat(false);
                gb9Var4.setAnimation(on6Var.a);
                return;
        }
    }
}
