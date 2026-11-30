package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class uj3 implements xg4 {
    public final Context a;
    public final dk3 b;

    public uj3(dk3 dk3Var, Context context) {
        this.b = dk3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        dk3 dk3Var = this.b;
        if (i != 0 || dk3Var.f0[1].getVisibility() == 0 || dk3Var.l2) {
            boolean z = dk3Var.k3;
            ck3[] ck3VarArr = dk3Var.f0;
            if (z) {
                ck3 ck3Var = ck3VarArr[0];
                ck3Var.setTranslationX((-f) * ck3Var.getMeasuredWidth());
                ck3[] ck3VarArr2 = dk3Var.f0;
                ck3VarArr2[1].setTranslationX(ck3VarArr2[0].getMeasuredWidth() - (f * dk3Var.f0[0].getMeasuredWidth()));
            } else {
                ck3 ck3Var2 = ck3VarArr[0];
                ck3Var2.setTranslationX(ck3Var2.getMeasuredWidth() * f);
                ck3[] ck3VarArr3 = dk3Var.f0;
                ck3VarArr3[1].setTranslationX((f * ck3VarArr3[0].getMeasuredWidth()) - dk3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                ck3[] ck3VarArr4 = dk3Var.f0;
                ck3 ck3Var3 = ck3VarArr4[0];
                ck3VarArr4[0] = ck3VarArr4[1];
                ck3VarArr4[1] = ck3Var3;
                ck3Var3.setVisibility(8);
                dk3Var.i5(true);
                dk3Var.o5(false);
                dk3Var.E5(-1, true);
                dk3Var.A0.Q = false;
                dk3Var.L2(dk3Var.f0[0]);
                dk3Var.f0[0].d.getClass();
                dk3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(id7 id7Var) {
        boolean c = id7Var.c();
        dk3 dk3Var = this.b;
        if (c) {
            no4.c1(dk3Var, id7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
        String M0 = sc6.M0(2131750747, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131750746, null);
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131751555, null), new w72(this, id7Var, (byte) 27));
        dk3Var.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, dk3Var.getResourceProvider());
        }
    }

    @Override
    public final void e() {
        this.b.Q4(true, false);
    }

    @Override
    public final boolean g(defpackage.ah4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj3.g(ah4):boolean");
    }

    @Override
    public final boolean i() {
        gv5 gv5Var = this.b.M0;
        if (gv5Var != null && gv5Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void l(int i) {
        c((id7) this.b.getMessagesController().T0().get(i));
    }

    @Override
    public final void p(int i, int i2) {
        int i3 = 0;
        while (true) {
            ck3[] ck3VarArr = this.b.f0;
            if (i3 < ck3VarArr.length) {
                ck3 ck3Var = ck3VarArr[i3];
                int i4 = ck3Var.h;
                if (i4 == i) {
                    ck3Var.h = i2;
                } else if (i4 == i2) {
                    ck3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int q(int i) {
        dk3 dk3Var = this.b;
        if (dk3Var.T0 != 3) {
            if (i == dk3Var.A0.getDefaultTabId()) {
                return dk3Var.getMessagesStorage().L;
            }
            ArrayList T0 = dk3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((id7) dk3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void s(yg4 yg4Var, boolean z) {
        int i;
        int i2;
        dk3 dk3Var = this.b;
        int i3 = dk3Var.f0[0].h;
        int i4 = yg4Var.a;
        if (i3 != i4) {
            if (yg4Var.f) {
                dk3Var.A0.n(i4);
                i2 = ((e) dk3Var).currentAccount;
                dk3Var.showDialog(new o56(3, i2, null, this.a, dk3Var));
                return;
            }
            ArrayList T0 = dk3Var.getMessagesController().T0();
            if (!yg4Var.e && ((i = yg4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            ck3 ck3Var = dk3Var.f0[1];
            ck3Var.h = yg4Var.a;
            ck3Var.setVisibility(0);
            ck3[] ck3VarArr = dk3Var.f0;
            ck3VarArr[1].setTranslationX(ck3VarArr[0].getMeasuredWidth());
            dk3Var.i5(false);
            dk3Var.m5(true);
            dk3Var.E5(yg4Var.a, true);
            dk3Var.k3 = z;
        }
    }
}
