package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class pk3 implements ai4 {
    public final Context a;
    public final yk3 b;

    public pk3(yk3 yk3Var, Context context) {
        this.b = yk3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        yk3 yk3Var = this.b;
        if (i != 0 || yk3Var.f0[1].getVisibility() == 0 || yk3Var.l2) {
            boolean z = yk3Var.k3;
            xk3[] xk3VarArr = yk3Var.f0;
            if (z) {
                xk3 xk3Var = xk3VarArr[0];
                xk3Var.setTranslationX((-f) * xk3Var.getMeasuredWidth());
                xk3[] xk3VarArr2 = yk3Var.f0;
                xk3VarArr2[1].setTranslationX(xk3VarArr2[0].getMeasuredWidth() - (f * yk3Var.f0[0].getMeasuredWidth()));
            } else {
                xk3 xk3Var2 = xk3VarArr[0];
                xk3Var2.setTranslationX(xk3Var2.getMeasuredWidth() * f);
                xk3[] xk3VarArr3 = yk3Var.f0;
                xk3VarArr3[1].setTranslationX((f * xk3VarArr3[0].getMeasuredWidth()) - yk3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                xk3[] xk3VarArr4 = yk3Var.f0;
                xk3 xk3Var3 = xk3VarArr4[0];
                xk3VarArr4[0] = xk3VarArr4[1];
                xk3VarArr4[1] = xk3Var3;
                xk3Var3.setVisibility(8);
                yk3Var.j5(true);
                yk3Var.p5(false);
                yk3Var.F5(-1, true);
                yk3Var.A0.Q = false;
                yk3Var.M2(yk3Var.f0[0]);
                yk3Var.f0[0].d.getClass();
                yk3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(lf7 lf7Var) {
        boolean c = lf7Var.c();
        yk3 yk3Var = this.b;
        if (c) {
            op4.W0(yk3Var, lf7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk3Var.getParentActivity());
        String M0 = ue6.M0(2131750747, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131750746, null);
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131751555, null), new r82(this, lf7Var, (byte) 27));
        yk3Var.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            cub.X(textView, etb.q7, yk3Var.getResourceProvider());
        }
    }

    @Override
    public final void e() {
        this.b.R4(true, false);
    }

    @Override
    public final boolean k(defpackage.di4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk3.k(di4):boolean");
    }

    @Override
    public final boolean o() {
        hx5 hx5Var = this.b.M0;
        if (hx5Var != null && hx5Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void r(int i) {
        c((lf7) this.b.getMessagesController().T0().get(i));
    }

    @Override
    public final void s(int i, int i2) {
        int i3 = 0;
        while (true) {
            xk3[] xk3VarArr = this.b.f0;
            if (i3 < xk3VarArr.length) {
                xk3 xk3Var = xk3VarArr[i3];
                int i4 = xk3Var.h;
                if (i4 == i) {
                    xk3Var.h = i2;
                } else if (i4 == i2) {
                    xk3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int u(int i) {
        yk3 yk3Var = this.b;
        if (yk3Var.T0 != 3) {
            if (i == yk3Var.A0.getDefaultTabId()) {
                return yk3Var.getMessagesStorage().L;
            }
            ArrayList T0 = yk3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((lf7) yk3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void z(bi4 bi4Var, boolean z) {
        int i;
        int i2;
        yk3 yk3Var = this.b;
        int i3 = yk3Var.f0[0].h;
        int i4 = bi4Var.a;
        if (i3 != i4) {
            if (bi4Var.f) {
                yk3Var.A0.n(i4);
                i2 = ((e) yk3Var).currentAccount;
                yk3Var.showDialog(new o76(3, i2, null, this.a, yk3Var));
                return;
            }
            ArrayList T0 = yk3Var.getMessagesController().T0();
            if (!bi4Var.e && ((i = bi4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            xk3 xk3Var = yk3Var.f0[1];
            xk3Var.h = bi4Var.a;
            xk3Var.setVisibility(0);
            xk3[] xk3VarArr = yk3Var.f0;
            xk3VarArr[1].setTranslationX(xk3VarArr[0].getMeasuredWidth());
            yk3Var.j5(false);
            yk3Var.n5(true);
            yk3Var.F5(bi4Var.a, true);
            yk3Var.k3 = z;
        }
    }
}
