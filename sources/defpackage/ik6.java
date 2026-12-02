package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ik6 implements Runnable {
    public final byte a;
    public final vk6 b;

    public ik6(vk6 vk6Var, byte b) {
        this.a = b;
        this.b = vk6Var;
    }

    @Override
    public final void run() {
        em2[] em2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        vk6 vk6Var = this.b;
        switch (b) {
            case 0:
                o79 o79Var = vk6Var.H;
                ql2 ql2Var = vk6Var.f;
                byte b2 = vk6Var.i0;
                if (b2 != 3 && (em2VarArr = ql2Var.f) != null) {
                    for (int length = em2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || ql2Var.f[length].length() != 0) {
                            ql2Var.f[length].requestFocus();
                            em2 em2Var = ql2Var.f[length];
                            em2Var.setSelection(em2Var.length());
                            vk6Var.v0.M1(ql2Var.f[length]);
                        }
                    }
                }
                l79 l79Var = vk6Var.a;
                if (l79Var != null) {
                    l79Var.start();
                }
                if (b2 == 15) {
                    o79Var.getAnimatedDrawable().I(0, false, false);
                    o79Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                ol.d3(new ik6(vk6Var, (byte) 6));
                return;
            case 2:
                ej6 ej6Var = vk6Var.x;
                vk6Var.t0 = false;
                while (true) {
                    em2[] em2VarArr2 = vk6Var.f.f;
                    if (i < em2VarArr2.length) {
                        em2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (vk6Var.i0 == 15) {
                            view = vk6Var.G;
                        } else {
                            view = vk6Var.E;
                        }
                        if (ej6Var.getCurrentView() != view) {
                            ej6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                ol.d3(new ik6(vk6Var, (byte) 4));
                return;
            case 4:
                o79 o79Var2 = vk6Var.s;
                o79Var2.setAutoRepeat(true);
                l79 l79Var2 = vk6Var.R;
                l79Var2.I(0, false, false);
                l79Var2.F(1);
                o79Var2.setAnimation(l79Var2);
                o79Var2.d();
                return;
            case 5:
                try {
                    vk6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vk6Var.getContext());
                String M0 = pf6.M0(2131742342, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.a0(null, null, 2131752507, utb.k(new StringBuilder("+"), vk6Var.d, fc8.f()));
                alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                pdVar.setOnDismissListener(new qk6(vk6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                l79 l79Var3 = vk6Var.S;
                l79Var3.u0 = new ik6(vk6Var, (byte) 8);
                o79 o79Var3 = vk6Var.s;
                o79Var3.setAutoRepeat(false);
                l79Var3.I(0, false, false);
                o79Var3.setAnimation(l79Var3);
                o79Var3.d();
                return;
            case 7:
                vk6Var.postDelayed(new ik6(vk6Var, (byte) 9), 150L);
                return;
            case 8:
                ol.d3(new ik6(vk6Var, (byte) 10));
                return;
            case 9:
                ql2 ql2Var2 = vk6Var.f;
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
                o79 o79Var4 = vk6Var.s;
                o79Var4.setAutoRepeat(false);
                o79Var4.setAnimation(vk6Var.a);
                return;
        }
    }
}
