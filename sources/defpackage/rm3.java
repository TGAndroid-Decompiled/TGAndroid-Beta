package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class rm3 implements wk4 {
    public final Context a;
    public final an3 b;

    public rm3(an3 an3Var, Context context) {
        this.b = an3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        an3 an3Var = this.b;
        if (i != 0 || an3Var.i0[1].getVisibility() == 0 || an3Var.o2) {
            boolean z = an3Var.n3;
            zm3[] zm3VarArr = an3Var.i0;
            if (z) {
                zm3 zm3Var = zm3VarArr[0];
                zm3Var.setTranslationX((-f) * zm3Var.getMeasuredWidth());
                zm3[] zm3VarArr2 = an3Var.i0;
                zm3VarArr2[1].setTranslationX(zm3VarArr2[0].getMeasuredWidth() - (f * an3Var.i0[0].getMeasuredWidth()));
            } else {
                zm3 zm3Var2 = zm3VarArr[0];
                zm3Var2.setTranslationX(zm3Var2.getMeasuredWidth() * f);
                zm3[] zm3VarArr3 = an3Var.i0;
                zm3VarArr3[1].setTranslationX((f * zm3VarArr3[0].getMeasuredWidth()) - an3Var.i0[0].getMeasuredWidth());
            }
            if (i == 0) {
                zm3[] zm3VarArr4 = an3Var.i0;
                zm3 zm3Var3 = zm3VarArr4[0];
                zm3VarArr4[0] = zm3VarArr4[1];
                zm3VarArr4[1] = zm3Var3;
                zm3Var3.setVisibility(8);
                an3Var.r5(true);
                an3Var.x5(false);
                an3Var.N5(-1, true);
                an3Var.D0.T = false;
                an3Var.T2(an3Var.i0[0]);
                an3Var.i0[0].d.getClass();
                an3Var.i0[1].d.getClass();
            }
        }
    }

    public final void b(sj7 sj7Var) {
        boolean c = sj7Var.c();
        an3 an3Var = this.b;
        if (c) {
            js4.X0(an3Var, sj7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(an3Var.getParentActivity());
        String M0 = fj6.M0(2131750713, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131750712, null);
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131751521, null), new f92(this, sj7Var, (byte) 29));
        an3Var.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, an3Var.getResourceProvider());
        }
    }

    @Override
    public final boolean c() {
        return !this.b.o2;
    }

    @Override
    public final void f() {
        this.b.Z4(true, false);
    }

    @Override
    public final boolean g(defpackage.zk4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm3.g(zk4):boolean");
    }

    @Override
    public final boolean h() {
        h16 h16Var = this.b.P0;
        if (h16Var != null && h16Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(int i) {
        b((sj7) this.b.getMessagesController().V0().get(i));
    }

    @Override
    public final void j(int i, int i2) {
        int i3 = 0;
        while (true) {
            zm3[] zm3VarArr = this.b.i0;
            if (i3 < zm3VarArr.length) {
                zm3 zm3Var = zm3VarArr[i3];
                int i4 = zm3Var.h;
                if (i4 == i) {
                    zm3Var.h = i2;
                } else if (i4 == i2) {
                    zm3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int l(int i) {
        an3 an3Var = this.b;
        if (an3Var.W0 != 3) {
            if (i == an3Var.D0.getDefaultTabId()) {
                return an3Var.getMessagesStorage().O;
            }
            ArrayList V0 = an3Var.getMessagesController().V0();
            if (i >= 0 && i < V0.size()) {
                return ((sj7) an3Var.getMessagesController().V0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void r(xk4 xk4Var, boolean z) {
        int i;
        int i2;
        an3 an3Var = this.b;
        int i3 = an3Var.i0[0].h;
        int i4 = xk4Var.a;
        if (i3 != i4) {
            if (xk4Var.f) {
                an3Var.D0.n(i4);
                i2 = ((e) an3Var).currentAccount;
                an3Var.showDialog(new kb6(3, i2, null, this.a, an3Var));
                return;
            }
            ArrayList V0 = an3Var.getMessagesController().V0();
            if (!xk4Var.e && ((i = xk4Var.a) < 0 || i >= V0.size())) {
                return;
            }
            zm3 zm3Var = an3Var.i0[1];
            zm3Var.h = xk4Var.a;
            zm3Var.setVisibility(0);
            zm3[] zm3VarArr = an3Var.i0;
            zm3VarArr[1].setTranslationX(zm3VarArr[0].getMeasuredWidth());
            an3Var.r5(false);
            an3Var.v5(true);
            an3Var.N5(xk4Var.a, true);
            an3Var.n3 = z;
        }
    }
}
