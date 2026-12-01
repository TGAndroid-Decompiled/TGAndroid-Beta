package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class f77 extends pb9 {
    public final Context c;
    public final em0 d;
    public final y00 e;
    public final boolean f;
    public final z08 h;

    public f77(z08 z08Var, Context context, em0 em0Var, y00 y00Var, boolean z) {
        this.h = z08Var;
        this.c = context;
        this.d = em0Var;
        this.e = y00Var;
        this.f = z;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((z77) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        boolean z2;
        r77 d;
        boolean z3;
        z08 z08Var = this.h;
        ArrayList arrayList = z08Var.u0;
        z77 z77Var = (z77) arrayList.get((arrayList.size() - 1) - i);
        View view = vc9Var.a;
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            u77 u77Var = z08Var.v0;
            if (u77Var != null && (d = u77Var.d(z77Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            u77 u77Var2 = z08Var.v0;
            if (u77Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            yc2Var.z3(z77Var, u77Var2, z2, z, false, false);
        } else if (view instanceof rl1) {
            ((rl1) view).setMessageObject(z77Var);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        h77 h77Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new vc9(new d77(this, context, h77Var));
        }
        e77 e77Var = new e77(this, context, yfc.t0, h77Var);
        e77Var.f6 = true;
        return new vc9(e77Var);
    }
}
