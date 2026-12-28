package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class qm3 implements vk4 {
    public final Context a;
    public final zm3 b;

    public qm3(zm3 zm3Var, Context context) {
        this.b = zm3Var;
        this.a = context;
    }

    @Override
    public final void a(float f) {
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        zm3 zm3Var = this.b;
        if (i != 0 || zm3Var.i0[1].getVisibility() == 0 || zm3Var.o2) {
            boolean z = zm3Var.n3;
            ym3[] ym3VarArr = zm3Var.i0;
            if (z) {
                ym3 ym3Var = ym3VarArr[0];
                ym3Var.setTranslationX((-f) * ym3Var.getMeasuredWidth());
                ym3[] ym3VarArr2 = zm3Var.i0;
                ym3VarArr2[1].setTranslationX(ym3VarArr2[0].getMeasuredWidth() - (f * zm3Var.i0[0].getMeasuredWidth()));
            } else {
                ym3 ym3Var2 = ym3VarArr[0];
                ym3Var2.setTranslationX(ym3Var2.getMeasuredWidth() * f);
                ym3[] ym3VarArr3 = zm3Var.i0;
                ym3VarArr3[1].setTranslationX((f * ym3VarArr3[0].getMeasuredWidth()) - zm3Var.i0[0].getMeasuredWidth());
            }
            if (i == 0) {
                ym3[] ym3VarArr4 = zm3Var.i0;
                ym3 ym3Var3 = ym3VarArr4[0];
                ym3VarArr4[0] = ym3VarArr4[1];
                ym3VarArr4[1] = ym3Var3;
                ym3Var3.setVisibility(8);
                zm3Var.r5(true);
                zm3Var.x5(false);
                zm3Var.N5(-1, true);
                zm3Var.D0.T = false;
                zm3Var.T2(zm3Var.i0[0]);
                zm3Var.i0[0].d.getClass();
                zm3Var.i0[1].d.getClass();
            }
        }
    }

    public final void b(ni7 ni7Var) {
        boolean c = ni7Var.c();
        zm3 zm3Var = this.b;
        if (c) {
            is4.X0(zm3Var, ni7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zm3Var.getParentActivity());
        String M0 = ki6.M0(2131750713, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131750712, null);
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131751521, null), new e92(this, ni7Var, (byte) 29));
        zm3Var.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, zm3Var.getResourceProvider());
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
    public final boolean g(defpackage.yk4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qm3.g(yk4):boolean");
    }

    @Override
    public final boolean h() {
        g16 g16Var = this.b.P0;
        if (g16Var != null && g16Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(int i) {
        b((ni7) this.b.getMessagesController().V0().get(i));
    }

    @Override
    public final void j(int i, int i2) {
        int i3 = 0;
        while (true) {
            ym3[] ym3VarArr = this.b.i0;
            if (i3 < ym3VarArr.length) {
                ym3 ym3Var = ym3VarArr[i3];
                int i4 = ym3Var.h;
                if (i4 == i) {
                    ym3Var.h = i2;
                } else if (i4 == i2) {
                    ym3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int l(int i) {
        zm3 zm3Var = this.b;
        if (zm3Var.W0 != 3) {
            if (i == zm3Var.D0.getDefaultTabId()) {
                return zm3Var.getMessagesStorage().O;
            }
            ArrayList V0 = zm3Var.getMessagesController().V0();
            if (i >= 0 && i < V0.size()) {
                return ((ni7) zm3Var.getMessagesController().V0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void r(wk4 wk4Var, boolean z) {
        int i;
        int i2;
        zm3 zm3Var = this.b;
        int i3 = zm3Var.i0[0].h;
        int i4 = wk4Var.a;
        if (i3 != i4) {
            if (wk4Var.f) {
                zm3Var.D0.n(i4);
                i2 = ((e) zm3Var).currentAccount;
                zm3Var.showDialog(new gb6(3, i2, null, this.a, zm3Var));
                return;
            }
            ArrayList V0 = zm3Var.getMessagesController().V0();
            if (!wk4Var.e && ((i = wk4Var.a) < 0 || i >= V0.size())) {
                return;
            }
            ym3 ym3Var = zm3Var.i0[1];
            ym3Var.h = wk4Var.a;
            ym3Var.setVisibility(0);
            ym3[] ym3VarArr = zm3Var.i0;
            ym3VarArr[1].setTranslationX(ym3VarArr[0].getMeasuredWidth());
            zm3Var.r5(false);
            zm3Var.v5(true);
            zm3Var.N5(wk4Var.a, true);
            zm3Var.n3 = z;
        }
    }
}
