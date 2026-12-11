package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class rl3 implements mj4 {
    public final Context a;
    public final am3 b;

    public rl3(am3 am3Var, Context context) {
        this.b = am3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        am3 am3Var = this.b;
        if (i != 0 || am3Var.f0[1].getVisibility() == 0 || am3Var.l2) {
            boolean z = am3Var.k3;
            zl3[] zl3VarArr = am3Var.f0;
            if (z) {
                zl3 zl3Var = zl3VarArr[0];
                zl3Var.setTranslationX((-f) * zl3Var.getMeasuredWidth());
                zl3[] zl3VarArr2 = am3Var.f0;
                zl3VarArr2[1].setTranslationX(zl3VarArr2[0].getMeasuredWidth() - (f * am3Var.f0[0].getMeasuredWidth()));
            } else {
                zl3 zl3Var2 = zl3VarArr[0];
                zl3Var2.setTranslationX(zl3Var2.getMeasuredWidth() * f);
                zl3[] zl3VarArr3 = am3Var.f0;
                zl3VarArr3[1].setTranslationX((f * zl3VarArr3[0].getMeasuredWidth()) - am3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                zl3[] zl3VarArr4 = am3Var.f0;
                zl3 zl3Var3 = zl3VarArr4[0];
                zl3VarArr4[0] = zl3VarArr4[1];
                zl3VarArr4[1] = zl3Var3;
                zl3Var3.setVisibility(8);
                am3Var.k5(true);
                am3Var.q5(false);
                am3Var.G5(-1, true);
                am3Var.A0.Q = false;
                am3Var.M2(am3Var.f0[0]);
                am3Var.f0[0].d.getClass();
                am3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(qh7 qh7Var) {
        boolean c = qh7Var.c();
        am3 am3Var = this.b;
        if (c) {
            xq4.W0(am3Var, qh7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(am3Var.getParentActivity());
        String M0 = jh6.M0(2131750749, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131750748, null);
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131751557, null), new l92(this, qh7Var, (byte) 27));
        am3Var.showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, am3Var.getResourceProvider());
        }
    }

    @Override
    public final void d() {
        this.b.S4(true, false);
    }

    @Override
    public final boolean f(defpackage.pj4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl3.f(pj4):boolean");
    }

    @Override
    public final boolean g() {
        uz5 uz5Var = this.b.M0;
        if (uz5Var != null && uz5Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(int i) {
        c((qh7) this.b.getMessagesController().T0().get(i));
    }

    @Override
    public final void j(int i, int i2) {
        int i3 = 0;
        while (true) {
            zl3[] zl3VarArr = this.b.f0;
            if (i3 < zl3VarArr.length) {
                zl3 zl3Var = zl3VarArr[i3];
                int i4 = zl3Var.h;
                if (i4 == i) {
                    zl3Var.h = i2;
                } else if (i4 == i2) {
                    zl3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int n(int i) {
        am3 am3Var = this.b;
        if (am3Var.T0 != 3) {
            if (i == am3Var.A0.getDefaultTabId()) {
                return am3Var.getMessagesStorage().L;
            }
            ArrayList T0 = am3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((qh7) am3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void y(nj4 nj4Var, boolean z) {
        int i;
        int i2;
        am3 am3Var = this.b;
        int i3 = am3Var.f0[0].h;
        int i4 = nj4Var.a;
        if (i3 != i4) {
            if (nj4Var.f) {
                am3Var.A0.n(i4);
                i2 = ((e) am3Var).currentAccount;
                am3Var.showDialog(new da6(3, i2, null, this.a, am3Var));
                return;
            }
            ArrayList T0 = am3Var.getMessagesController().T0();
            if (!nj4Var.e && ((i = nj4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            zl3 zl3Var = am3Var.f0[1];
            zl3Var.h = nj4Var.a;
            zl3Var.setVisibility(0);
            zl3[] zl3VarArr = am3Var.f0;
            zl3VarArr[1].setTranslationX(zl3VarArr[0].getMeasuredWidth());
            am3Var.k5(false);
            am3Var.o5(true);
            am3Var.G5(nj4Var.a, true);
            am3Var.k3 = z;
        }
    }
}
