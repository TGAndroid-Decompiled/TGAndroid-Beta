package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class jl3 implements vi4 {
    public final Context a;
    public final sl3 b;

    public jl3(sl3 sl3Var, Context context) {
        this.b = sl3Var;
        this.a = context;
    }

    @Override
    public final void I(wi4 wi4Var, boolean z) {
        int i;
        int i2;
        sl3 sl3Var = this.b;
        int i3 = sl3Var.f0[0].h;
        int i4 = wi4Var.a;
        if (i3 != i4) {
            if (wi4Var.f) {
                sl3Var.A0.n(i4);
                i2 = ((e) sl3Var).currentAccount;
                sl3Var.showDialog(new k86(3, i2, null, this.a, sl3Var));
                return;
            }
            ArrayList T0 = sl3Var.getMessagesController().T0();
            if (!wi4Var.e && ((i = wi4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            rl3 rl3Var = sl3Var.f0[1];
            rl3Var.h = wi4Var.a;
            rl3Var.setVisibility(0);
            rl3[] rl3VarArr = sl3Var.f0;
            rl3VarArr[1].setTranslationX(rl3VarArr[0].getMeasuredWidth());
            sl3Var.j5(false);
            sl3Var.n5(true);
            sl3Var.F5(wi4Var.a, true);
            sl3Var.k3 = z;
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        sl3 sl3Var = this.b;
        if (i != 0 || sl3Var.f0[1].getVisibility() == 0 || sl3Var.l2) {
            boolean z = sl3Var.k3;
            rl3[] rl3VarArr = sl3Var.f0;
            if (z) {
                rl3 rl3Var = rl3VarArr[0];
                rl3Var.setTranslationX((-f) * rl3Var.getMeasuredWidth());
                rl3[] rl3VarArr2 = sl3Var.f0;
                rl3VarArr2[1].setTranslationX(rl3VarArr2[0].getMeasuredWidth() - (f * sl3Var.f0[0].getMeasuredWidth()));
            } else {
                rl3 rl3Var2 = rl3VarArr[0];
                rl3Var2.setTranslationX(rl3Var2.getMeasuredWidth() * f);
                rl3[] rl3VarArr3 = sl3Var.f0;
                rl3VarArr3[1].setTranslationX((f * rl3VarArr3[0].getMeasuredWidth()) - sl3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                rl3[] rl3VarArr4 = sl3Var.f0;
                rl3 rl3Var3 = rl3VarArr4[0];
                rl3VarArr4[0] = rl3VarArr4[1];
                rl3VarArr4[1] = rl3Var3;
                rl3Var3.setVisibility(8);
                sl3Var.j5(true);
                sl3Var.p5(false);
                sl3Var.F5(-1, true);
                sl3Var.A0.Q = false;
                sl3Var.M2(sl3Var.f0[0]);
                sl3Var.f0[0].d.getClass();
                sl3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(gg7 gg7Var) {
        boolean c = gg7Var.c();
        sl3 sl3Var = this.b;
        if (c) {
            jq4.W0(sl3Var, gg7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl3Var.getParentActivity());
        String M0 = qf6.M0(2131750747, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131750746, null);
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131751555, null), new f92(this, gg7Var, (byte) 27));
        sl3Var.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, sl3Var.getResourceProvider());
        }
    }

    @Override
    public final void e() {
        this.b.R4(true, false);
    }

    @Override
    public final boolean k(defpackage.yi4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl3.k(yi4):boolean");
    }

    @Override
    public final boolean o() {
        dy5 dy5Var = this.b.M0;
        if (dy5Var != null && dy5Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void p(int i) {
        c((gg7) this.b.getMessagesController().T0().get(i));
    }

    @Override
    public final void r(int i, int i2) {
        int i3 = 0;
        while (true) {
            rl3[] rl3VarArr = this.b.f0;
            if (i3 < rl3VarArr.length) {
                rl3 rl3Var = rl3VarArr[i3];
                int i4 = rl3Var.h;
                if (i4 == i) {
                    rl3Var.h = i2;
                } else if (i4 == i2) {
                    rl3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int u(int i) {
        sl3 sl3Var = this.b;
        if (sl3Var.T0 != 3) {
            if (i == sl3Var.A0.getDefaultTabId()) {
                return sl3Var.getMessagesStorage().L;
            }
            ArrayList T0 = sl3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((gg7) sl3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }
}
