package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class sl3 implements mj4 {
    public final Context a;
    public final bm3 b;

    public sl3(bm3 bm3Var, Context context) {
        this.b = bm3Var;
        this.a = context;
    }

    @Override
    public final int E(int i) {
        bm3 bm3Var = this.b;
        if (bm3Var.T0 != 3) {
            if (i == bm3Var.A0.getDefaultTabId()) {
                return bm3Var.getMessagesStorage().L;
            }
            ArrayList T0 = bm3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((di7) bm3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void L(nj4 nj4Var, boolean z) {
        int i;
        int i2;
        bm3 bm3Var = this.b;
        int i3 = bm3Var.f0[0].h;
        int i4 = nj4Var.a;
        if (i3 != i4) {
            if (nj4Var.f) {
                bm3Var.A0.n(i4);
                i2 = ((e) bm3Var).currentAccount;
                bm3Var.showDialog(new fa6(3, i2, null, this.a, bm3Var));
                return;
            }
            ArrayList T0 = bm3Var.getMessagesController().T0();
            if (!nj4Var.e && ((i = nj4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            am3 am3Var = bm3Var.f0[1];
            am3Var.h = nj4Var.a;
            am3Var.setVisibility(0);
            am3[] am3VarArr = bm3Var.f0;
            am3VarArr[1].setTranslationX(am3VarArr[0].getMeasuredWidth());
            bm3Var.j5(false);
            bm3Var.n5(true);
            bm3Var.F5(nj4Var.a, true);
            bm3Var.k3 = z;
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        bm3 bm3Var = this.b;
        if (i != 0 || bm3Var.f0[1].getVisibility() == 0 || bm3Var.l2) {
            boolean z = bm3Var.k3;
            am3[] am3VarArr = bm3Var.f0;
            if (z) {
                am3 am3Var = am3VarArr[0];
                am3Var.setTranslationX((-f) * am3Var.getMeasuredWidth());
                am3[] am3VarArr2 = bm3Var.f0;
                am3VarArr2[1].setTranslationX(am3VarArr2[0].getMeasuredWidth() - (f * bm3Var.f0[0].getMeasuredWidth()));
            } else {
                am3 am3Var2 = am3VarArr[0];
                am3Var2.setTranslationX(am3Var2.getMeasuredWidth() * f);
                am3[] am3VarArr3 = bm3Var.f0;
                am3VarArr3[1].setTranslationX((f * am3VarArr3[0].getMeasuredWidth()) - bm3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                am3[] am3VarArr4 = bm3Var.f0;
                am3 am3Var3 = am3VarArr4[0];
                am3VarArr4[0] = am3VarArr4[1];
                am3VarArr4[1] = am3Var3;
                am3Var3.setVisibility(8);
                bm3Var.j5(true);
                bm3Var.p5(false);
                bm3Var.F5(-1, true);
                bm3Var.A0.Q = false;
                bm3Var.L2(bm3Var.f0[0]);
                bm3Var.f0[0].d.getClass();
                bm3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(di7 di7Var) {
        boolean c = di7Var.c();
        bm3 bm3Var = this.b;
        if (c) {
            zq4.W0(bm3Var, di7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bm3Var.getParentActivity());
        String M0 = kh6.M0(2131750748, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131750747, null);
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131751556, null), new n92(this, di7Var, (byte) 27));
        bm3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, bm3Var.getResourceProvider());
        }
    }

    @Override
    public final void d() {
        this.b.R4(true, false);
    }

    @Override
    public final boolean f(defpackage.pj4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl3.f(pj4):boolean");
    }

    @Override
    public final boolean g() {
        wz5 wz5Var = this.b.M0;
        if (wz5Var != null && wz5Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(int i) {
        c((di7) this.b.getMessagesController().T0().get(i));
    }

    @Override
    public final void z(int i, int i2) {
        int i3 = 0;
        while (true) {
            am3[] am3VarArr = this.b.f0;
            if (i3 < am3VarArr.length) {
                am3 am3Var = am3VarArr[i3];
                int i4 = am3Var.h;
                if (i4 == i) {
                    am3Var.h = i2;
                } else if (i4 == i2) {
                    am3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }
}
