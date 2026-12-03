package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class a87 extends lc9 {
    public final Context c;
    public final rm0 d;
    public final m10 e;
    public final boolean f;
    public final t18 h;

    public a87(t18 t18Var, Context context, rm0 rm0Var, m10 m10Var, boolean z) {
        this.h = t18Var;
        this.c = context;
        this.d = rm0Var;
        this.e = m10Var;
        this.f = z;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((u87) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        m87 d;
        boolean z3;
        t18 t18Var = this.h;
        ArrayList arrayList = t18Var.u0;
        u87 u87Var = (u87) arrayList.get((arrayList.size() - 1) - i);
        View view = pd9Var.a;
        if (view instanceof md2) {
            md2 md2Var = (md2) view;
            p87 p87Var = t18Var.v0;
            if (p87Var != null && (d = p87Var.d(u87Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            p87 p87Var2 = t18Var.v0;
            if (p87Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            md2Var.z3(u87Var, p87Var2, z2, z, false, false);
        } else if (view instanceof fm1) {
            ((fm1) view).setMessageObject(u87Var);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        c87 c87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new pd9(new y77(this, context, c87Var));
        }
        z77 z77Var = new z77(this, context, ygc.t0, c87Var);
        z77Var.i6 = true;
        return new pd9(z77Var);
    }
}
