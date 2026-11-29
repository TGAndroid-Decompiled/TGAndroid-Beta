package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class rk3 implements fh4 {
    public final Context a;
    public final bl3 b;

    public rk3(bl3 bl3Var, Context context) {
        this.b = bl3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        bl3 bl3Var = this.b;
        if (i != 0 || bl3Var.f0[1].getVisibility() == 0 || bl3Var.l2) {
            boolean z = bl3Var.k3;
            al3[] al3VarArr = bl3Var.f0;
            if (z) {
                al3 al3Var = al3VarArr[0];
                al3Var.setTranslationX((-f) * al3Var.getMeasuredWidth());
                al3[] al3VarArr2 = bl3Var.f0;
                al3VarArr2[1].setTranslationX(al3VarArr2[0].getMeasuredWidth() - (f * bl3Var.f0[0].getMeasuredWidth()));
            } else {
                al3 al3Var2 = al3VarArr[0];
                al3Var2.setTranslationX(al3Var2.getMeasuredWidth() * f);
                al3[] al3VarArr3 = bl3Var.f0;
                al3VarArr3[1].setTranslationX((f * al3VarArr3[0].getMeasuredWidth()) - bl3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                al3[] al3VarArr4 = bl3Var.f0;
                al3 al3Var3 = al3VarArr4[0];
                al3VarArr4[0] = al3VarArr4[1];
                al3VarArr4[1] = al3Var3;
                al3Var3.setVisibility(8);
                bl3Var.j5(true);
                bl3Var.p5(false);
                bl3Var.F5(-1, true);
                bl3Var.A0.Q = false;
                bl3Var.M2(bl3Var.f0[0]);
                bl3Var.f0[0].d.getClass();
                bl3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(ee7 ee7Var) {
        boolean c = ee7Var.c();
        bl3 bl3Var = this.b;
        if (c) {
            so4.c1(bl3Var, ee7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getParentActivity());
        String M0 = nd6.M0(2131750723, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131750722, null);
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131751531, null), new t82(this, ee7Var, (byte) 27));
        bl3Var.showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, bl3Var.getResourceProvider());
        }
    }

    @Override
    public final void e() {
        this.b.R4(true, false);
    }

    @Override
    public final boolean f(defpackage.ih4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk3.f(ih4):boolean");
    }

    @Override
    public final boolean i() {
        bw5 bw5Var = this.b.M0;
        if (bw5Var != null && bw5Var.E()) {
            return true;
        }
        return false;
    }

    @Override
    public final void j(int i) {
        c((ee7) this.b.getMessagesController().U0().get(i));
    }

    @Override
    public final void k(int i, int i2) {
        int i3 = 0;
        while (true) {
            al3[] al3VarArr = this.b.f0;
            if (i3 < al3VarArr.length) {
                al3 al3Var = al3VarArr[i3];
                int i4 = al3Var.h;
                if (i4 == i) {
                    al3Var.h = i2;
                } else if (i4 == i2) {
                    al3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int m(int i) {
        bl3 bl3Var = this.b;
        if (bl3Var.T0 != 3) {
            if (i == bl3Var.A0.getDefaultTabId()) {
                return bl3Var.getMessagesStorage().L;
            }
            ArrayList U0 = bl3Var.getMessagesController().U0();
            if (i >= 0 && i < U0.size()) {
                return ((ee7) bl3Var.getMessagesController().U0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void p(gh4 gh4Var, boolean z) {
        int i;
        int i2;
        bl3 bl3Var = this.b;
        int i3 = bl3Var.f0[0].h;
        int i4 = gh4Var.a;
        if (i3 != i4) {
            if (gh4Var.f) {
                bl3Var.A0.n(i4);
                i2 = ((e) bl3Var).currentAccount;
                bl3Var.showDialog(new j66(3, i2, null, this.a, bl3Var));
                return;
            }
            ArrayList U0 = bl3Var.getMessagesController().U0();
            if (!gh4Var.e && ((i = gh4Var.a) < 0 || i >= U0.size())) {
                return;
            }
            al3 al3Var = bl3Var.f0[1];
            al3Var.h = gh4Var.a;
            al3Var.setVisibility(0);
            al3[] al3VarArr = bl3Var.f0;
            al3VarArr[1].setTranslationX(al3VarArr[0].getMeasuredWidth());
            bl3Var.j5(false);
            bl3Var.n5(true);
            bl3Var.F5(gh4Var.a, true);
            bl3Var.k3 = z;
        }
    }
}
