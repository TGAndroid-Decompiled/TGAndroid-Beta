package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rt6 implements Runnable {
    public final byte a;
    public final fu6 b;

    public rt6(fu6 fu6Var, byte b) {
        this.a = b;
        this.b = fu6Var;
    }

    @Override
    public final void run() {
        cp2[] cp2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        fu6 fu6Var = this.b;
        switch (b) {
            case 0:
                yi9 yi9Var = fu6Var.K;
                byte b2 = fu6Var.l0;
                po2 po2Var = fu6Var.f;
                bv6 bv6Var = fu6Var.y0;
                if (bv6Var.I1()) {
                    cn.x1(fu6Var);
                } else if (b2 != 3 && (cp2VarArr = po2Var.f) != null) {
                    for (int length = cp2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || po2Var.f[length].length() != 0) {
                            po2Var.f[length].requestFocus();
                            cp2 cp2Var = po2Var.f[length];
                            cp2Var.setSelection(cp2Var.length());
                            bv6Var.d2(po2Var.f[length]);
                        }
                    }
                }
                vi9 vi9Var = fu6Var.a;
                if (vi9Var != null) {
                    vi9Var.start();
                }
                if (b2 == 15) {
                    yi9Var.getAnimatedDrawable().J(0, false, false);
                    yi9Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                cn.g3(new rt6(fu6Var, (byte) 6));
                return;
            case 2:
                ls6 ls6Var = fu6Var.x;
                fu6Var.w0 = false;
                while (true) {
                    cp2[] cp2VarArr2 = fu6Var.f.f;
                    if (i < cp2VarArr2.length) {
                        cp2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (fu6Var.l0 == 15) {
                            view = fu6Var.J;
                        } else {
                            view = fu6Var.H;
                        }
                        if (ls6Var.getCurrentView() != view) {
                            ls6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                cn.g3(new rt6(fu6Var, (byte) 4));
                return;
            case 4:
                yi9 yi9Var2 = fu6Var.s;
                yi9Var2.setAutoRepeat(true);
                vi9 vi9Var2 = fu6Var.U;
                vi9Var2.J(0, false, false);
                vi9Var2.G(1);
                yi9Var2.setAnimation(vi9Var2);
                yi9Var2.d();
                return;
            case 5:
                try {
                    fu6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fu6Var.getContext());
                String M0 = uo6.M0(2131742144, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.a0(null, null, 2131752477, bxb.k(new StringBuilder("+"), fu6Var.d, an8.g()));
                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                efVar.setOnDismissListener(new bu6(fu6Var, (byte) 2));
                alertDialog$Builder.o();
                return;
            case 6:
                vi9 vi9Var3 = fu6Var.V;
                vi9Var3.v0 = new rt6(fu6Var, (byte) 8);
                yi9 yi9Var3 = fu6Var.s;
                yi9Var3.setAutoRepeat(false);
                vi9Var3.J(0, false, false);
                yi9Var3.setAnimation(vi9Var3);
                yi9Var3.d();
                return;
            case 7:
                fu6Var.postDelayed(new rt6(fu6Var, (byte) 9), 150L);
                return;
            case 8:
                cn.g3(new rt6(fu6Var, (byte) 10));
                return;
            case 9:
                po2 po2Var2 = fu6Var.f;
                po2Var2.e = false;
                po2Var2.f[0].requestFocus();
                while (true) {
                    cp2[] cp2VarArr3 = po2Var2.f;
                    if (i < cp2VarArr3.length) {
                        cp2VarArr3[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                yi9 yi9Var4 = fu6Var.s;
                yi9Var4.setAutoRepeat(false);
                yi9Var4.setAnimation(fu6Var.a);
                return;
        }
    }
}
