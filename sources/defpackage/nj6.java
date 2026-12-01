package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nj6 implements Runnable {
    public final byte a;
    public final ak6 b;

    public nj6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override
    public final void run() {
        rl2[] rl2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                r69 r69Var = ak6Var.H;
                dl2 dl2Var = ak6Var.f;
                byte b2 = ak6Var.i0;
                if (b2 != 3 && (rl2VarArr = dl2Var.f) != null) {
                    for (int length = rl2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || dl2Var.f[length].length() != 0) {
                            dl2Var.f[length].requestFocus();
                            rl2 rl2Var = dl2Var.f[length];
                            rl2Var.setSelection(rl2Var.length());
                            ak6Var.v0.L1(dl2Var.f[length]);
                        }
                    }
                }
                o69 o69Var = ak6Var.a;
                if (o69Var != null) {
                    o69Var.start();
                }
                if (b2 == 15) {
                    r69Var.getAnimatedDrawable().I(0, false, false);
                    r69Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                gl.d3(new nj6(ak6Var, (byte) 6));
                return;
            case 2:
                ji6 ji6Var = ak6Var.x;
                ak6Var.t0 = false;
                while (true) {
                    rl2[] rl2VarArr2 = ak6Var.f.f;
                    if (i < rl2VarArr2.length) {
                        rl2VarArr2[i].A(0.0f);
                        i++;
                    } else {
                        if (ak6Var.i0 == 15) {
                            view = ak6Var.G;
                        } else {
                            view = ak6Var.E;
                        }
                        if (ji6Var.getCurrentView() != view) {
                            ji6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                gl.d3(new nj6(ak6Var, (byte) 4));
                return;
            case 4:
                r69 r69Var2 = ak6Var.s;
                r69Var2.setAutoRepeat(true);
                o69 o69Var2 = ak6Var.R;
                o69Var2.I(0, false, false);
                o69Var2.F(1);
                r69Var2.setAnimation(o69Var2);
                r69Var2.d();
                return;
            case 5:
                try {
                    ak6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getContext());
                String M0 = ue6.M0(2131742348, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.a0(null, null, 2131752507, ksb.l(new StringBuilder("+"), ak6Var.d, lb8.f()));
                alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                hdVar.setOnDismissListener(new vj6(ak6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                o69 o69Var3 = ak6Var.S;
                o69Var3.u0 = new nj6(ak6Var, (byte) 8);
                r69 r69Var3 = ak6Var.s;
                r69Var3.setAutoRepeat(false);
                o69Var3.I(0, false, false);
                r69Var3.setAnimation(o69Var3);
                r69Var3.d();
                return;
            case 7:
                ak6Var.postDelayed(new nj6(ak6Var, (byte) 9), 150L);
                return;
            case 8:
                gl.d3(new nj6(ak6Var, (byte) 10));
                return;
            case 9:
                dl2 dl2Var2 = ak6Var.f;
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
                r69 r69Var4 = ak6Var.s;
                r69Var4.setAutoRepeat(false);
                r69Var4.setAnimation(ak6Var.a);
                return;
        }
    }
}
