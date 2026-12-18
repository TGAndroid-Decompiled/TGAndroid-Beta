package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class so3 implements rn4 {
    public final Context a;
    public final bp3 b;

    public so3(bp3 bp3Var, Context context) {
        this.b = bp3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        bp3 bp3Var = this.b;
        if (i != 0 || bp3Var.i0[1].getVisibility() == 0 || bp3Var.o2) {
            boolean z = bp3Var.n3;
            ap3[] ap3VarArr = bp3Var.i0;
            if (z) {
                ap3 ap3Var = ap3VarArr[0];
                ap3Var.setTranslationX((-f) * ap3Var.getMeasuredWidth());
                ap3[] ap3VarArr2 = bp3Var.i0;
                ap3VarArr2[1].setTranslationX(ap3VarArr2[0].getMeasuredWidth() - (f * bp3Var.i0[0].getMeasuredWidth()));
            } else {
                ap3 ap3Var2 = ap3VarArr[0];
                ap3Var2.setTranslationX(ap3Var2.getMeasuredWidth() * f);
                ap3[] ap3VarArr3 = bp3Var.i0;
                ap3VarArr3[1].setTranslationX((f * ap3VarArr3[0].getMeasuredWidth()) - bp3Var.i0[0].getMeasuredWidth());
            }
            if (i == 0) {
                ap3[] ap3VarArr4 = bp3Var.i0;
                ap3 ap3Var3 = ap3VarArr4[0];
                ap3VarArr4[0] = ap3VarArr4[1];
                ap3VarArr4[1] = ap3Var3;
                ap3Var3.setVisibility(8);
                bp3Var.r5(true);
                bp3Var.y5(false);
                bp3Var.O5(-1, true);
                bp3Var.D0.T = false;
                bp3Var.T2(bp3Var.i0[0]);
                bp3Var.i0[0].d.getClass();
                bp3Var.i0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.o2;
    }

    public final void c(ko7 ko7Var) {
        boolean c = ko7Var.c();
        bp3 bp3Var = this.b;
        if (c) {
            jv4.W0(bp3Var, ko7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bp3Var.getParentActivity());
        String M0 = on6.M0(2131750749, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131750748, null);
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131751557, null), new oa2(this, ko7Var, (byte) 28));
        bp3Var.showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, bp3Var.getResourceProvider());
        }
    }

    @Override
    public final void e() {
        this.b.Z4(true, false);
    }

    @Override
    public final boolean f(defpackage.un4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.so3.f(un4):boolean");
    }

    @Override
    public final boolean h() {
        y56 y56Var = this.b.P0;
        if (y56Var != null && y56Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void j(int i) {
        c((ko7) this.b.getMessagesController().T0().get(i));
    }

    @Override
    public final void l(int i, int i2) {
        int i3 = 0;
        while (true) {
            ap3[] ap3VarArr = this.b.i0;
            if (i3 < ap3VarArr.length) {
                ap3 ap3Var = ap3VarArr[i3];
                int i4 = ap3Var.h;
                if (i4 == i) {
                    ap3Var.h = i2;
                } else if (i4 == i2) {
                    ap3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int m(int i) {
        bp3 bp3Var = this.b;
        if (bp3Var.W0 != 3) {
            if (i == bp3Var.D0.getDefaultTabId()) {
                return bp3Var.getMessagesStorage().O;
            }
            ArrayList T0 = bp3Var.getMessagesController().T0();
            if (i >= 0 && i < T0.size()) {
                return ((ko7) bp3Var.getMessagesController().T0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void p(sn4 sn4Var, boolean z) {
        int i;
        int i2;
        bp3 bp3Var = this.b;
        int i3 = bp3Var.i0[0].h;
        int i4 = sn4Var.a;
        if (i3 != i4) {
            if (sn4Var.f) {
                bp3Var.D0.n(i4);
                i2 = ((e) bp3Var).currentAccount;
                bp3Var.showDialog(new ig6(3, i2, null, this.a, bp3Var));
                return;
            }
            ArrayList T0 = bp3Var.getMessagesController().T0();
            if (!sn4Var.e && ((i = sn4Var.a) < 0 || i >= T0.size())) {
                return;
            }
            ap3 ap3Var = bp3Var.i0[1];
            ap3Var.h = sn4Var.a;
            ap3Var.setVisibility(0);
            ap3[] ap3VarArr = bp3Var.i0;
            ap3VarArr[1].setTranslationX(ap3VarArr[0].getMeasuredWidth());
            bp3Var.r5(false);
            bp3Var.w5(true);
            bp3Var.O5(sn4Var.a, true);
            bp3Var.n3 = z;
        }
    }
}
