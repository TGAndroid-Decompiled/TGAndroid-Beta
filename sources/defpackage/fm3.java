package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class fm3 implements bk4 {
    public final Context a;
    public final om3 b;

    public fm3(om3 om3Var, Context context) {
        this.b = om3Var;
        this.a = context;
    }

    @Override
    public final void M(int i, int i2) {
        int i3 = 0;
        while (true) {
            nm3[] nm3VarArr = this.b.f0;
            if (i3 < nm3VarArr.length) {
                nm3 nm3Var = nm3VarArr[i3];
                int i4 = nm3Var.h;
                if (i4 == i) {
                    nm3Var.h = i2;
                } else if (i4 == i2) {
                    nm3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int N(int i) {
        om3 om3Var = this.b;
        if (om3Var.T0 != 3) {
            if (i == om3Var.A0.getDefaultTabId()) {
                return om3Var.getMessagesStorage().L;
            }
            ArrayList T0 = om3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((ti7) om3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void O(ck4 ck4Var, boolean z) {
        int i;
        int i2;
        om3 om3Var = this.b;
        int i3 = om3Var.f0[0].h;
        int i4 = ck4Var.a;
        if (i3 != i4) {
            if (ck4Var.f) {
                om3Var.A0.n(i4);
                i2 = ((e) om3Var).currentAccount;
                om3Var.showDialog(new eb6(3, i2, null, this.a, om3Var));
                return;
            }
            ArrayList T0 = om3Var.getMessagesController().T0();
            if (!ck4Var.e && ((i = ck4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            nm3 nm3Var = om3Var.f0[1];
            nm3Var.h = ck4Var.a;
            nm3Var.setVisibility(0);
            nm3[] nm3VarArr = om3Var.f0;
            nm3VarArr[1].setTranslationX(nm3VarArr[0].getMeasuredWidth());
            om3Var.k5(false);
            om3Var.o5(true);
            om3Var.G5(ck4Var.a, true);
            om3Var.k3 = z;
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        om3 om3Var = this.b;
        if (i != 0 || om3Var.f0[1].getVisibility() == 0 || om3Var.l2) {
            boolean z = om3Var.k3;
            nm3[] nm3VarArr = om3Var.f0;
            if (z) {
                nm3 nm3Var = nm3VarArr[0];
                nm3Var.setTranslationX((-f) * nm3Var.getMeasuredWidth());
                nm3[] nm3VarArr2 = om3Var.f0;
                nm3VarArr2[1].setTranslationX(nm3VarArr2[0].getMeasuredWidth() - (f * om3Var.f0[0].getMeasuredWidth()));
            } else {
                nm3 nm3Var2 = nm3VarArr[0];
                nm3Var2.setTranslationX(nm3Var2.getMeasuredWidth() * f);
                nm3[] nm3VarArr3 = om3Var.f0;
                nm3VarArr3[1].setTranslationX((f * nm3VarArr3[0].getMeasuredWidth()) - om3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                nm3[] nm3VarArr4 = om3Var.f0;
                nm3 nm3Var3 = nm3VarArr4[0];
                nm3VarArr4[0] = nm3VarArr4[1];
                nm3VarArr4[1] = nm3Var3;
                nm3Var3.setVisibility(8);
                om3Var.k5(true);
                om3Var.q5(false);
                om3Var.G5(-1, true);
                om3Var.A0.Q = false;
                om3Var.M2(om3Var.f0[0]);
                om3Var.f0[0].d.getClass();
                om3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(ti7 ti7Var) {
        boolean c = ti7Var.c();
        om3 om3Var = this.b;
        if (c) {
            nr4.W0(om3Var, ti7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(om3Var.getParentActivity());
        String M0 = ki6.M0(2131750749, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131750748, null);
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        alertDialog$Builder.j(ki6.M0(2131751557, null), new l92(this, ti7Var, (byte) 27));
        om3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            izb.X(textView, gyb.k7, om3Var.getResourceProvider());
        }
    }

    @Override
    public final void d() {
        this.b.S4(true, false);
    }

    @Override
    public final boolean f(defpackage.ek4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm3.f(ek4):boolean");
    }

    @Override
    public final boolean k() {
        v06 v06Var = this.b.M0;
        if (v06Var != null && v06Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void v(int i) {
        c((ti7) this.b.getMessagesController().T0().get(i));
    }
}
