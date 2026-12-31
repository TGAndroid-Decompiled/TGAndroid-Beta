package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lk6 implements Runnable {
    public final byte a;
    public final yk6 b;

    public lk6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override
    public final void run() {
        vk2[] vk2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                d79 d79Var = yk6Var.K;
                byte b2 = yk6Var.l0;
                ik2 ik2Var = yk6Var.f;
                tl6 tl6Var = yk6Var.y0;
                if (tl6Var.I1()) {
                    pm.x1(yk6Var);
                } else if (b2 != 3 && (vk2VarArr = ik2Var.f) != null) {
                    for (int length = vk2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || ik2Var.f[length].length() != 0) {
                            ik2Var.f[length].requestFocus();
                            vk2 vk2Var = ik2Var.f[length];
                            vk2Var.setSelection(vk2Var.length());
                            tl6Var.d2(ik2Var.f[length]);
                        }
                    }
                }
                a79 a79Var = yk6Var.a;
                if (a79Var != null) {
                    a79Var.start();
                }
                if (b2 == 15) {
                    d79Var.getAnimatedDrawable().J(0, false, false);
                    d79Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                pm.h3(new lk6(yk6Var, (byte) 5));
                return;
            case 2:
                dj6 dj6Var = yk6Var.x;
                yk6Var.w0 = false;
                while (true) {
                    vk2[] vk2VarArr2 = yk6Var.f.f;
                    if (i < vk2VarArr2.length) {
                        vk2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        if (yk6Var.l0 == 15) {
                            view = yk6Var.J;
                        } else {
                            view = yk6Var.H;
                        }
                        if (dj6Var.getCurrentView() != view) {
                            dj6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                pm.h3(new lk6(yk6Var, (byte) 4));
                return;
            case 4:
                d79 d79Var2 = yk6Var.s;
                d79Var2.setAutoRepeat(true);
                a79 a79Var2 = yk6Var.U;
                a79Var2.J(0, false, false);
                a79Var2.G(1);
                d79Var2.setAnimation(a79Var2);
                d79Var2.d();
                return;
            case 5:
                a79 a79Var3 = yk6Var.V;
                a79Var3.v0 = new lk6(yk6Var, (byte) 8);
                d79 d79Var3 = yk6Var.s;
                d79Var3.setAutoRepeat(false);
                a79Var3.J(0, false, false);
                d79Var3.setAnimation(a79Var3);
                d79Var3.d();
                return;
            case 6:
                try {
                    yk6Var.y0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getContext());
                String M0 = rf6.M0(2131742107, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.a0(null, null, 2131752477, loa.m(new StringBuilder("+"), yk6Var.d, oc8.g()));
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                bfVar.setOnDismissListener(new uk6(yk6Var, (byte) 2));
                alertDialog$Builder.o();
                return;
            case 7:
                yk6Var.postDelayed(new lk6(yk6Var, (byte) 9), 150L);
                return;
            case 8:
                pm.h3(new lk6(yk6Var, (byte) 10));
                return;
            case 9:
                ik2 ik2Var2 = yk6Var.f;
                ik2Var2.e = false;
                ik2Var2.f[0].requestFocus();
                while (true) {
                    vk2[] vk2VarArr3 = ik2Var2.f;
                    if (i < vk2VarArr3.length) {
                        vk2VarArr3[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                d79 d79Var4 = yk6Var.s;
                d79Var4.setAutoRepeat(false);
                d79Var4.setAnimation(yk6Var.a);
                return;
        }
    }
}
