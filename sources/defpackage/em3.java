package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class em3 implements yj4 {
    public final Context a;
    public final nm3 b;

    public em3(nm3 nm3Var, Context context) {
        this.b = nm3Var;
        this.a = context;
    }

    @Override
    public final void M(int i, int i2) {
        int i3 = 0;
        while (true) {
            mm3[] mm3VarArr = this.b.f0;
            if (i3 < mm3VarArr.length) {
                mm3 mm3Var = mm3VarArr[i3];
                int i4 = mm3Var.h;
                if (i4 == i) {
                    mm3Var.h = i2;
                } else if (i4 == i2) {
                    mm3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int N(int i) {
        nm3 nm3Var = this.b;
        if (nm3Var.T0 != 3) {
            if (i == nm3Var.A0.getDefaultTabId()) {
                return nm3Var.getMessagesStorage().L;
            }
            ArrayList T0 = nm3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((ni7) nm3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void O(zj4 zj4Var, boolean z) {
        int i;
        int i2;
        nm3 nm3Var = this.b;
        int i3 = nm3Var.f0[0].h;
        int i4 = zj4Var.a;
        if (i3 != i4) {
            if (zj4Var.f) {
                nm3Var.A0.n(i4);
                i2 = ((e) nm3Var).currentAccount;
                nm3Var.showDialog(new za6(3, i2, null, this.a, nm3Var));
                return;
            }
            ArrayList T0 = nm3Var.getMessagesController().T0();
            if (!zj4Var.e && ((i = zj4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            mm3 mm3Var = nm3Var.f0[1];
            mm3Var.h = zj4Var.a;
            mm3Var.setVisibility(0);
            mm3[] mm3VarArr = nm3Var.f0;
            mm3VarArr[1].setTranslationX(mm3VarArr[0].getMeasuredWidth());
            nm3Var.k5(false);
            nm3Var.o5(true);
            nm3Var.G5(zj4Var.a, true);
            nm3Var.k3 = z;
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        nm3 nm3Var = this.b;
        if (i != 0 || nm3Var.f0[1].getVisibility() == 0 || nm3Var.l2) {
            boolean z = nm3Var.k3;
            mm3[] mm3VarArr = nm3Var.f0;
            if (z) {
                mm3 mm3Var = mm3VarArr[0];
                mm3Var.setTranslationX((-f) * mm3Var.getMeasuredWidth());
                mm3[] mm3VarArr2 = nm3Var.f0;
                mm3VarArr2[1].setTranslationX(mm3VarArr2[0].getMeasuredWidth() - (f * nm3Var.f0[0].getMeasuredWidth()));
            } else {
                mm3 mm3Var2 = mm3VarArr[0];
                mm3Var2.setTranslationX(mm3Var2.getMeasuredWidth() * f);
                mm3[] mm3VarArr3 = nm3Var.f0;
                mm3VarArr3[1].setTranslationX((f * mm3VarArr3[0].getMeasuredWidth()) - nm3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                mm3[] mm3VarArr4 = nm3Var.f0;
                mm3 mm3Var3 = mm3VarArr4[0];
                mm3VarArr4[0] = mm3VarArr4[1];
                mm3VarArr4[1] = mm3Var3;
                mm3Var3.setVisibility(8);
                nm3Var.k5(true);
                nm3Var.q5(false);
                nm3Var.G5(-1, true);
                nm3Var.A0.Q = false;
                nm3Var.M2(nm3Var.f0[0]);
                nm3Var.f0[0].d.getClass();
                nm3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(ni7 ni7Var) {
        boolean c = ni7Var.c();
        nm3 nm3Var = this.b;
        if (c) {
            kr4.W0(nm3Var, ni7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nm3Var.getParentActivity());
        String M0 = fi6.M0(2131750749, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131750748, null);
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.j(fi6.M0(2131751557, null), new l92(this, ni7Var, (byte) 27));
        nm3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, nm3Var.getResourceProvider());
        }
    }

    @Override
    public final void d() {
        this.b.S4(true, false);
    }

    @Override
    public final boolean f(defpackage.bk4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em3.f(bk4):boolean");
    }

    @Override
    public final boolean k() {
        q06 q06Var = this.b.M0;
        if (q06Var != null && q06Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void v(int i) {
        c((ni7) this.b.getMessagesController().T0().get(i));
    }
}
