package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class g77 extends sb9 {
    public final Context c;
    public final em0 d;
    public final y00 e;
    public final boolean f;
    public final c18 h;

    public g77(c18 c18Var, Context context, em0 em0Var, y00 y00Var, boolean z) {
        this.h = c18Var;
        this.c = context;
        this.d = em0Var;
        this.e = y00Var;
        this.f = z;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((a87) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        boolean z2;
        s77 d;
        boolean z3;
        c18 c18Var = this.h;
        ArrayList arrayList = c18Var.u0;
        a87 a87Var = (a87) arrayList.get((arrayList.size() - 1) - i);
        View view = yc9Var.a;
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            v77 v77Var = c18Var.v0;
            if (v77Var != null && (d = v77Var.d(a87Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            v77 v77Var2 = c18Var.v0;
            if (v77Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            yc2Var.z3(a87Var, v77Var2, z2, z, false, false);
        } else if (view instanceof rl1) {
            ((rl1) view).setMessageObject(a87Var);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        i77 i77Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new yc9(new e77(this, context, i77Var));
        }
        f77 f77Var = new f77(this, context, bgc.t0, i77Var);
        f77Var.f6 = true;
        return new yc9(f77Var);
    }
}
