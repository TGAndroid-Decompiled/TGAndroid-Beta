package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hi6 implements Runnable {
    public final byte a;
    public final vi6 b;

    public hi6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override
    public final void run() {
        vl2[] vl2VarArr;
        View view;
        byte b = this.a;
        int i = 0;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                t49 t49Var = vi6Var.H;
                il2 il2Var = vi6Var.f;
                byte b2 = vi6Var.i0;
                if (b2 != 3 && (vl2VarArr = il2Var.f) != null) {
                    for (int length = vl2VarArr.length - 1; length >= 0; length--) {
                        if (length == 0 || il2Var.f[length].length() != 0) {
                            il2Var.f[length].requestFocus();
                            vl2 vl2Var = il2Var.f[length];
                            vl2Var.setSelection(vl2Var.length());
                            vi6Var.v0.M1(il2Var.f[length]);
                        }
                    }
                }
                q49 q49Var = vi6Var.a;
                if (q49Var != null) {
                    q49Var.start();
                }
                if (b2 == 15) {
                    t49Var.getAnimatedDrawable().I(0, false, false);
                    t49Var.getAnimatedDrawable().start();
                    return;
                }
                return;
            case 1:
                hm.c3(new hi6(vi6Var, (byte) 6));
                return;
            case 2:
                ch6 ch6Var = vi6Var.x;
                vi6Var.t0 = false;
                while (true) {
                    vl2[] vl2VarArr2 = vi6Var.f.f;
                    if (i < vl2VarArr2.length) {
                        vl2VarArr2[i].A(0.0f);
                        i++;
                    } else {
                        if (vi6Var.i0 == 15) {
                            view = vi6Var.G;
                        } else {
                            view = vi6Var.E;
                        }
                        if (ch6Var.getCurrentView() != view) {
                            ch6Var.showNext();
                            return;
                        }
                        return;
                    }
                }
            case 3:
                hm.c3(new hi6(vi6Var, (byte) 4));
                return;
            case 4:
                t49 t49Var2 = vi6Var.s;
                t49Var2.setAutoRepeat(true);
                q49 q49Var2 = vi6Var.R;
                q49Var2.I(0, false, false);
                q49Var2.F(1);
                t49Var2.setAnimation(q49Var2);
                t49Var2.d();
                return;
            case 5:
                try {
                    vi6Var.v0.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getContext());
                String M0 = nd6.M0(2131742397, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.a0(null, null, 2131752483, yqb.k(new StringBuilder("+"), vi6Var.d, o98.f()));
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                ieVar.setOnDismissListener(new pi6(vi6Var, (byte) 1));
                alertDialog$Builder.o();
                return;
            case 6:
                q49 q49Var3 = vi6Var.S;
                q49Var3.u0 = new hi6(vi6Var, (byte) 8);
                t49 t49Var3 = vi6Var.s;
                t49Var3.setAutoRepeat(false);
                q49Var3.I(0, false, false);
                t49Var3.setAnimation(q49Var3);
                t49Var3.d();
                return;
            case 7:
                vi6Var.postDelayed(new hi6(vi6Var, (byte) 9), 150L);
                return;
            case 8:
                hm.c3(new hi6(vi6Var, (byte) 10));
                return;
            case 9:
                il2 il2Var2 = vi6Var.f;
                il2Var2.e = false;
                il2Var2.f[0].requestFocus();
                while (true) {
                    vl2[] vl2VarArr3 = il2Var2.f;
                    if (i < vl2VarArr3.length) {
                        vl2VarArr3[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                t49 t49Var4 = vi6Var.s;
                t49Var4.setAutoRepeat(false);
                t49Var4.setAnimation(vi6Var.a);
                return;
        }
    }
}
