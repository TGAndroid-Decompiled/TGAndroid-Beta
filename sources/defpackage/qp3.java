package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class qp3 implements no4 {
    public final Context a;
    public final zp3 b;

    public qp3(zp3 zp3Var, Context context) {
        this.b = zp3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        zp3 zp3Var = this.b;
        if (i != 0 || zp3Var.i0[1].getVisibility() == 0 || zp3Var.o2) {
            boolean z = zp3Var.n3;
            yp3[] yp3VarArr = zp3Var.i0;
            if (z) {
                yp3 yp3Var = yp3VarArr[0];
                yp3Var.setTranslationX((-f) * yp3Var.getMeasuredWidth());
                yp3[] yp3VarArr2 = zp3Var.i0;
                yp3VarArr2[1].setTranslationX(yp3VarArr2[0].getMeasuredWidth() - (f * zp3Var.i0[0].getMeasuredWidth()));
            } else {
                yp3 yp3Var2 = yp3VarArr[0];
                yp3Var2.setTranslationX(yp3Var2.getMeasuredWidth() * f);
                yp3[] yp3VarArr3 = zp3Var.i0;
                yp3VarArr3[1].setTranslationX((f * yp3VarArr3[0].getMeasuredWidth()) - zp3Var.i0[0].getMeasuredWidth());
            }
            if (i == 0) {
                yp3[] yp3VarArr4 = zp3Var.i0;
                yp3 yp3Var3 = yp3VarArr4[0];
                yp3VarArr4[0] = yp3VarArr4[1];
                yp3VarArr4[1] = yp3Var3;
                yp3Var3.setVisibility(8);
                zp3Var.r5(true);
                zp3Var.x5(false);
                zp3Var.N5(-1, true);
                zp3Var.D0.T = false;
                zp3Var.T2(zp3Var.i0[0]);
                zp3Var.i0[0].d.getClass();
                zp3Var.i0[1].d.getClass();
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.b.o2;
    }

    public final void c(qp7 qp7Var) {
        boolean c = qp7Var.c();
        zp3 zp3Var = this.b;
        if (c) {
            hw4.X0(zp3Var, qp7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zp3Var.getParentActivity());
        String M0 = qo6.M0(2131750713, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131750712, null);
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131751521, null), new eb2(this, qp7Var, (byte) 29));
        zp3Var.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, zp3Var.getResourceProvider());
        }
    }

    @Override
    public final void f() {
        this.b.Z4(true, false);
    }

    @Override
    public final boolean i(defpackage.qo4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp3.i(qo4):boolean");
    }

    @Override
    public final boolean l() {
        y66 y66Var = this.b.P0;
        if (y66Var != null && y66Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void n(int i) {
        c((qp7) this.b.getMessagesController().V0().get(i));
    }

    @Override
    public final void q(int i, int i2) {
        int i3 = 0;
        while (true) {
            yp3[] yp3VarArr = this.b.i0;
            if (i3 < yp3VarArr.length) {
                yp3 yp3Var = yp3VarArr[i3];
                int i4 = yp3Var.h;
                if (i4 == i) {
                    yp3Var.h = i2;
                } else if (i4 == i2) {
                    yp3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int r(int i) {
        zp3 zp3Var = this.b;
        if (zp3Var.W0 != 3) {
            if (i == zp3Var.D0.getDefaultTabId()) {
                return zp3Var.getMessagesStorage().O;
            }
            ArrayList V0 = zp3Var.getMessagesController().V0();
            if (i >= 0 && i < V0.size()) {
                return ((qp7) zp3Var.getMessagesController().V0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void t(oo4 oo4Var, boolean z) {
        int i;
        int i2;
        zp3 zp3Var = this.b;
        int i3 = zp3Var.i0[0].h;
        int i4 = oo4Var.a;
        if (i3 != i4) {
            if (oo4Var.f) {
                zp3Var.D0.n(i4);
                i2 = ((e) zp3Var).currentAccount;
                zp3Var.showDialog(new kh6(3, i2, null, this.a, zp3Var));
                return;
            }
            ArrayList V0 = zp3Var.getMessagesController().V0();
            if (!oo4Var.e && ((i = oo4Var.a) < 0 || i >= V0.size())) {
                return;
            }
            yp3 yp3Var = zp3Var.i0[1];
            yp3Var.h = oo4Var.a;
            yp3Var.setVisibility(0);
            yp3[] yp3VarArr = zp3Var.i0;
            yp3VarArr[1].setTranslationX(yp3VarArr[0].getMeasuredWidth());
            zp3Var.r5(false);
            zp3Var.v5(true);
            zp3Var.N5(oo4Var.a, true);
            zp3Var.n3 = z;
        }
    }
}
