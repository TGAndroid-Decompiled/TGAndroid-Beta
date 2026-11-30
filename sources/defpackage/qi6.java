package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qi6 implements Runnable {
    public final byte a;
    public final dj6 b;

    public qi6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override
    public final void run() {
        yk2[] yk2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                s59 s59Var = dj6Var.H;
                kk2 kk2Var = dj6Var.f;
                byte b2 = dj6Var.i0;
                if (b2 != 3 && (yk2VarArr = kk2Var.f) != null) {
                    for (int length = yk2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || kk2Var.f[length].length() != 0) {
                            kk2Var.f[length].requestFocus();
                            yk2 yk2Var = kk2Var.f[length];
                            yk2Var.setSelection(yk2Var.length());
                            dj6Var.v0.L1(kk2Var.f[length]);
                        }
                    }
                }
                p59 p59Var = dj6Var.a;
                if (p59Var != null) {
                    p59Var.start();
                }
                if (b2 == 15) {
                    s59Var.getAnimatedDrawable().I(0, false, false);
                    s59Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                hl.d3(new qi6(dj6Var, (byte) 6));
                return;
            case 2:
                mh6 mh6Var = dj6Var.x;
                dj6Var.t0 = false;
                while (true) {
                    yk2[] yk2VarArr2 = dj6Var.f.f;
                    if (i < yk2VarArr2.length) {
                        yk2VarArr2[i].A(0.0f);
                        i++;
                    } else {
                        if (dj6Var.i0 == 15) {
                            view = dj6Var.G;
                        } else {
                            view = dj6Var.E;
                        }
                        if (mh6Var.getCurrentView() != view) {
                            mh6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                hl.d3(new qi6(dj6Var, (byte) 4));
                return;
            case 4:
                s59 s59Var2 = dj6Var.s;
                s59Var2.setAutoRepeat(true);
                p59 p59Var2 = dj6Var.R;
                p59Var2.I(0, false, false);
                p59Var2.F(1);
                s59Var2.setAnimation(p59Var2);
                s59Var2.d();
                return;
            case 5:
                try {
                    dj6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dj6Var.getContext());
                String M0 = xd6.M0(2131742348, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.a0(null, null, 2131752507, irb.l(new StringBuilder("+"), dj6Var.d, ka8.f()));
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                idVar.setOnDismissListener(new yi6(dj6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                p59 p59Var3 = dj6Var.S;
                p59Var3.u0 = new qi6(dj6Var, (byte) 8);
                s59 s59Var3 = dj6Var.s;
                s59Var3.setAutoRepeat(false);
                p59Var3.I(0, false, false);
                s59Var3.setAnimation(p59Var3);
                s59Var3.d();
                return;
            case 7:
                dj6Var.postDelayed(new qi6(dj6Var, (byte) 9), 150L);
                return;
            case 8:
                hl.d3(new qi6(dj6Var, (byte) 10));
                return;
            case 9:
                kk2 kk2Var2 = dj6Var.f;
                kk2Var2.e = false;
                kk2Var2.f[0].requestFocus();
                while (true) {
                    yk2[] yk2VarArr3 = kk2Var2.f;
                    if (i < yk2VarArr3.length) {
                        yk2VarArr3[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                s59 s59Var4 = dj6Var.s;
                s59Var4.setAutoRepeat(false);
                s59Var4.setAnimation(dj6Var.a);
                return;
        }
    }
}
