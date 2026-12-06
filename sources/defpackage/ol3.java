package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ol3 implements ij4 {
    public final Context a;
    public final xl3 b;

    public ol3(xl3 xl3Var, Context context) {
        this.b = xl3Var;
        this.a = context;
    }

    @Override
    public final int A(int i) {
        xl3 xl3Var = this.b;
        if (xl3Var.T0 != 3) {
            if (i == xl3Var.A0.getDefaultTabId()) {
                return xl3Var.getMessagesStorage().L;
            }
            ArrayList T0 = xl3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((wg7) xl3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void E(jj4 jj4Var, boolean z) {
        int i;
        int i2;
        xl3 xl3Var = this.b;
        int i3 = xl3Var.f0[0].h;
        int i4 = jj4Var.a;
        if (i3 != i4) {
            if (jj4Var.f) {
                xl3Var.A0.n(i4);
                i2 = ((e) xl3Var).currentAccount;
                xl3Var.showDialog(new z86(3, i2, null, this.a, xl3Var));
                return;
            }
            ArrayList T0 = xl3Var.getMessagesController().T0();
            if (!jj4Var.e && ((i = jj4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            wl3 wl3Var = xl3Var.f0[1];
            wl3Var.h = jj4Var.a;
            wl3Var.setVisibility(0);
            wl3[] wl3VarArr = xl3Var.f0;
            wl3VarArr[1].setTranslationX(wl3VarArr[0].getMeasuredWidth());
            xl3Var.j5(false);
            xl3Var.n5(true);
            xl3Var.F5(jj4Var.a, true);
            xl3Var.k3 = z;
        }
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        xl3 xl3Var = this.b;
        if (i != 0 || xl3Var.f0[1].getVisibility() == 0 || xl3Var.l2) {
            boolean z = xl3Var.k3;
            wl3[] wl3VarArr = xl3Var.f0;
            if (z) {
                wl3 wl3Var = wl3VarArr[0];
                wl3Var.setTranslationX((-f) * wl3Var.getMeasuredWidth());
                wl3[] wl3VarArr2 = xl3Var.f0;
                wl3VarArr2[1].setTranslationX(wl3VarArr2[0].getMeasuredWidth() - (f * xl3Var.f0[0].getMeasuredWidth()));
            } else {
                wl3 wl3Var2 = wl3VarArr[0];
                wl3Var2.setTranslationX(wl3Var2.getMeasuredWidth() * f);
                wl3[] wl3VarArr3 = xl3Var.f0;
                wl3VarArr3[1].setTranslationX((f * wl3VarArr3[0].getMeasuredWidth()) - xl3Var.f0[0].getMeasuredWidth());
            }
            if (i == 0) {
                wl3[] wl3VarArr4 = xl3Var.f0;
                wl3 wl3Var3 = wl3VarArr4[0];
                wl3VarArr4[0] = wl3VarArr4[1];
                wl3VarArr4[1] = wl3Var3;
                wl3Var3.setVisibility(8);
                xl3Var.j5(true);
                xl3Var.p5(false);
                xl3Var.F5(-1, true);
                xl3Var.A0.Q = false;
                xl3Var.L2(xl3Var.f0[0]);
                xl3Var.f0[0].d.getClass();
                xl3Var.f0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(wg7 wg7Var) {
        boolean c = wg7Var.c();
        xl3 xl3Var = this.b;
        if (c) {
            tq4.W0(xl3Var, wg7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xl3Var.getParentActivity());
        String M0 = fg6.M0(2131750748, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131750747, null);
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131751556, null), new j92(this, wg7Var, (byte) 27));
        xl3Var.showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, xl3Var.getResourceProvider());
        }
    }

    @Override
    public final void d() {
        this.b.R4(true, false);
    }

    @Override
    public final boolean f(defpackage.lj4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ol3.f(lj4):boolean");
    }

    @Override
    public final boolean g() {
        sy5 sy5Var = this.b.M0;
        if (sy5Var != null && sy5Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void q(int i) {
        c((wg7) this.b.getMessagesController().T0().get(i));
    }

    @Override
    public final void w(int i, int i2) {
        int i3 = 0;
        while (true) {
            wl3[] wl3VarArr = this.b.f0;
            if (i3 < wl3VarArr.length) {
                wl3 wl3Var = wl3VarArr[i3];
                int i4 = wl3Var.h;
                if (i4 == i) {
                    wl3Var.h = i2;
                } else if (i4 == i2) {
                    wl3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }
}
