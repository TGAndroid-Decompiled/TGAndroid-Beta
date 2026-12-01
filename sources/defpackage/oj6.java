package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class oj6 implements Runnable {
    public final byte a;
    public final bk6 b;

    public oj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override
    public final void run() {
        rl2[] rl2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                u69 u69Var = bk6Var.H;
                dl2 dl2Var = bk6Var.f;
                byte b2 = bk6Var.i0;
                if (b2 != 3 && (rl2VarArr = dl2Var.f) != null) {
                    for (int length = rl2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || dl2Var.f[length].length() != 0) {
                            dl2Var.f[length].requestFocus();
                            rl2 rl2Var = dl2Var.f[length];
                            rl2Var.setSelection(rl2Var.length());
                            bk6Var.v0.L1(dl2Var.f[length]);
                        }
                    }
                }
                r69 r69Var = bk6Var.a;
                if (r69Var != null) {
                    r69Var.start();
                }
                if (b2 == 15) {
                    u69Var.getAnimatedDrawable().I(0, false, false);
                    u69Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                gl.d3(new oj6(bk6Var, (byte) 6));
                return;
            case 2:
                ki6 ki6Var = bk6Var.x;
                bk6Var.t0 = false;
                while (true) {
                    rl2[] rl2VarArr2 = bk6Var.f.f;
                    if (i < rl2VarArr2.length) {
                        rl2VarArr2[i].A(0.0f);
                        i++;
                    } else {
                        if (bk6Var.i0 == 15) {
                            view = bk6Var.G;
                        } else {
                            view = bk6Var.E;
                        }
                        if (ki6Var.getCurrentView() != view) {
                            ki6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                gl.d3(new oj6(bk6Var, (byte) 4));
                return;
            case 4:
                u69 u69Var2 = bk6Var.s;
                u69Var2.setAutoRepeat(true);
                r69 r69Var2 = bk6Var.R;
                r69Var2.I(0, false, false);
                r69Var2.F(1);
                u69Var2.setAnimation(r69Var2);
                u69Var2.d();
                return;
            case 5:
                try {
                    bk6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bk6Var.getContext());
                String M0 = ve6.M0(2131742348, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.a0(null, null, 2131752507, nsb.l(new StringBuilder("+"), bk6Var.d, ob8.f()));
                alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                hdVar.setOnDismissListener(new wj6(bk6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                r69 r69Var3 = bk6Var.S;
                r69Var3.u0 = new oj6(bk6Var, (byte) 8);
                u69 u69Var3 = bk6Var.s;
                u69Var3.setAutoRepeat(false);
                r69Var3.I(0, false, false);
                u69Var3.setAnimation(r69Var3);
                u69Var3.d();
                return;
            case 7:
                bk6Var.postDelayed(new oj6(bk6Var, (byte) 9), 150L);
                return;
            case 8:
                gl.d3(new oj6(bk6Var, (byte) 10));
                return;
            case 9:
                dl2 dl2Var2 = bk6Var.f;
                dl2Var2.e = false;
                dl2Var2.f[0].requestFocus();
                while (true) {
                    rl2[] rl2VarArr3 = dl2Var2.f;
                    if (i < rl2VarArr3.length) {
                        rl2VarArr3[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                u69 u69Var4 = bk6Var.s;
                u69Var4.setAutoRepeat(false);
                u69Var4.setAnimation(bk6Var.a);
                return;
        }
    }
}
