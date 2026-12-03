package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class il3 implements ui4 {
    public final Context a;
    public final rl3 b;

    public il3(rl3 rl3Var, Context context) {
        this.b = rl3Var;
        this.a = context;
    }

    @Override
    public final void I(vi4 vi4Var, boolean z) {
        int i;
        int i2;
        rl3 rl3Var = this.b;
        int i3 = rl3Var.f0[0].h;
        int i4 = vi4Var.a;
        if (i3 != i4) {
            if (vi4Var.f) {
                rl3Var.A0.n(i4);
                i2 = ((e) rl3Var).currentAccount;
                rl3Var.showDialog(new i86(3, i2, null, this.a, rl3Var));
                return;
            }
            ArrayList T0 = rl3Var.getMessagesController().T0();
            if (!vi4Var.e && ((i = vi4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            ql3 ql3Var = rl3Var.f0[1];
            ql3Var.h = vi4Var.a;
            ql3Var.setVisibility(0);
            ql3[] ql3VarArr = rl3Var.f0;
            ql3VarArr[1].setTranslationX(ql3VarArr[0].getMeasuredWidth());
            rl3Var.j5(false);
            rl3Var.n5(true);
            rl3Var.F5(vi4Var.a, true);
            rl3Var.k3 = z;
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        rl3 rl3Var = this.b;
        if (i != 0 || rl3Var.f0[1].getVisibility() == 0 || rl3Var.l2) {
            boolean z = rl3Var.k3;
            ql3[] ql3VarArr = rl3Var.f0;
            if (z) {
                ql3 ql3Var = ql3VarArr[0];
                ql3Var.setTranslationX((-f) * ql3Var.getMeasuredWidth());
                ql3[] ql3VarArr2 = rl3Var.f0;
                ql3VarArr2[1].setTranslationX(ql3VarArr2[0].getMeasuredWidth() - (f * rl3Var.f0[0].getMeasuredWidth()));
            } else {
                ql3 ql3Var2 = ql3VarArr[0];
                ql3Var2.setTranslationX(ql3Var2.getMeasuredWidth() * f);
                ql3[] ql3VarArr3 = rl3Var.f0;
                ql3VarArr3[1].setTranslationX((f * ql3VarArr3[0].getMeasuredWidth()) - rl3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                ql3[] ql3VarArr4 = rl3Var.f0;
                ql3 ql3Var3 = ql3VarArr4[0];
                ql3VarArr4[0] = ql3VarArr4[1];
                ql3VarArr4[1] = ql3Var3;
                ql3Var3.setVisibility(8);
                rl3Var.j5(true);
                rl3Var.p5(false);
                rl3Var.F5(-1, true);
                rl3Var.A0.Q = false;
                rl3Var.M2(rl3Var.f0[0]);
                rl3Var.f0[0].d.getClass();
                rl3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(eg7 eg7Var) {
        boolean c = eg7Var.c();
        rl3 rl3Var = this.b;
        if (c) {
            hq4.W0(rl3Var, eg7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
        String M0 = of6.M0(2131750747, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131750746, null);
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(of6.M0(2131751555, null), new e92(this, eg7Var, (byte) 27));
        rl3Var.showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, rl3Var.getResourceProvider());
        }
    }

    @Override
    public final void e() {
        this.b.R4(true, false);
    }

    @Override
    public final boolean k(defpackage.xi4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il3.k(xi4):boolean");
    }

    @Override
    public final boolean o() {
        by5 by5Var = this.b.M0;
        if (by5Var != null && by5Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void p(int i) {
        c((eg7) this.b.getMessagesController().T0().get(i));
    }

    @Override
    public final void r(int i, int i2) {
        int i3 = 0;
        while (true) {
            ql3[] ql3VarArr = this.b.f0;
            if (i3 < ql3VarArr.length) {
                ql3 ql3Var = ql3VarArr[i3];
                int i4 = ql3Var.h;
                if (i4 == i) {
                    ql3Var.h = i2;
                } else if (i4 == i2) {
                    ql3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int u(int i) {
        rl3 rl3Var = this.b;
        if (rl3Var.T0 != 3) {
            if (i == rl3Var.A0.getDefaultTabId()) {
                return rl3Var.getMessagesStorage().L;
            }
            ArrayList T0 = rl3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((eg7) rl3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }
}
