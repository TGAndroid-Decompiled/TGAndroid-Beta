package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class vp3 implements uo4 {
    public final Context a;
    public final eq3 b;

    public vp3(eq3 eq3Var, Context context) {
        this.b = eq3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        eq3 eq3Var = this.b;
        if (i != 0 || eq3Var.i0[1].getVisibility() == 0 || eq3Var.o2) {
            boolean z = eq3Var.n3;
            dq3[] dq3VarArr = eq3Var.i0;
            if (z) {
                dq3 dq3Var = dq3VarArr[0];
                dq3Var.setTranslationX((-f) * dq3Var.getMeasuredWidth());
                dq3[] dq3VarArr2 = eq3Var.i0;
                dq3VarArr2[1].setTranslationX(dq3VarArr2[0].getMeasuredWidth() - (f * eq3Var.i0[0].getMeasuredWidth()));
            } else {
                dq3 dq3Var2 = dq3VarArr[0];
                dq3Var2.setTranslationX(dq3Var2.getMeasuredWidth() * f);
                dq3[] dq3VarArr3 = eq3Var.i0;
                dq3VarArr3[1].setTranslationX((f * dq3VarArr3[0].getMeasuredWidth()) - eq3Var.i0[0].getMeasuredWidth());
            }
            if (i == 0) {
                dq3[] dq3VarArr4 = eq3Var.i0;
                dq3 dq3Var3 = dq3VarArr4[0];
                dq3VarArr4[0] = dq3VarArr4[1];
                dq3VarArr4[1] = dq3Var3;
                dq3Var3.setVisibility(8);
                eq3Var.r5(true);
                eq3Var.x5(false);
                eq3Var.N5(-1, true);
                eq3Var.D0.T = false;
                eq3Var.T2(eq3Var.i0[0]);
                eq3Var.i0[0].d.getClass();
                eq3Var.i0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.o2;
    }

    public final void c(ip7 ip7Var) {
        boolean c = ip7Var.c();
        eq3 eq3Var = this.b;
        if (c) {
            lw4.X0(eq3Var, ip7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eq3Var.getParentActivity());
        String M0 = uo6.M0(2131750713, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131750712, null);
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131751521, null), new jb2(this, ip7Var, (byte) 28));
        eq3Var.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, eq3Var.getResourceProvider());
        }
    }

    @Override
    public final void e() {
        this.b.Z4(true, false);
    }

    @Override
    public final boolean f(defpackage.xo4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp3.f(xo4):boolean");
    }

    @Override
    public final boolean h() {
        d76 d76Var = this.b.P0;
        if (d76Var != null && d76Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(int i) {
        c((ip7) this.b.getMessagesController().V0().get(i));
    }

    @Override
    public final void m(int i, int i2) {
        int i3 = 0;
        while (true) {
            dq3[] dq3VarArr = this.b.i0;
            if (i3 < dq3VarArr.length) {
                dq3 dq3Var = dq3VarArr[i3];
                int i4 = dq3Var.h;
                if (i4 == i) {
                    dq3Var.h = i2;
                } else if (i4 == i2) {
                    dq3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int o(int i) {
        eq3 eq3Var = this.b;
        if (eq3Var.W0 != 3) {
            if (i == eq3Var.D0.getDefaultTabId()) {
                return eq3Var.getMessagesStorage().O;
            }
            ArrayList V0 = eq3Var.getMessagesController().V0();
            if (i >= 0 && i < V0.size()) {
                return ((ip7) eq3Var.getMessagesController().V0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void r(vo4 vo4Var, boolean z) {
        int i;
        int i2;
        eq3 eq3Var = this.b;
        int i3 = eq3Var.i0[0].h;
        int i4 = vo4Var.a;
        if (i3 != i4) {
            if (vo4Var.f) {
                eq3Var.D0.n(i4);
                i2 = ((e) eq3Var).currentAccount;
                eq3Var.showDialog(new ph6(3, i2, null, this.a, eq3Var));
                return;
            }
            ArrayList V0 = eq3Var.getMessagesController().V0();
            if (!vo4Var.e && ((i = vo4Var.a) < 0 || i >= V0.size())) {
                return;
            }
            dq3 dq3Var = eq3Var.i0[1];
            dq3Var.h = vo4Var.a;
            dq3Var.setVisibility(0);
            dq3[] dq3VarArr = eq3Var.i0;
            dq3VarArr[1].setTranslationX(dq3VarArr[0].getMeasuredWidth());
            eq3Var.r5(false);
            eq3Var.v5(true);
            eq3Var.N5(vo4Var.a, true);
            eq3Var.n3 = z;
        }
    }
}
