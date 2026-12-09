package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class v97 extends gf9 {
    public final Context c;
    public final bn0 d;
    public final w10 e;
    public final boolean f;
    public final o48 h;

    public v97(o48 o48Var, Context context, bn0 bn0Var, w10 w10Var, boolean z) {
        this.h = o48Var;
        this.c = context;
        this.d = bn0Var;
        this.e = w10Var;
        this.f = z;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((pa7) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        boolean z2;
        ha7 d;
        boolean z3;
        o48 o48Var = this.h;
        ArrayList arrayList = o48Var.u0;
        pa7 pa7Var = (pa7) arrayList.get((arrayList.size() - 1) - i);
        View view = ig9Var.a;
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            ka7 ka7Var = o48Var.v0;
            if (ka7Var != null && (d = ka7Var.d(pa7Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            ka7 ka7Var2 = o48Var.v0;
            if (ka7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            vd2Var.w3(pa7Var, ka7Var2, z2, z, false, false);
        } else if (view instanceof pm1) {
            ((pm1) view).setMessageObject(pa7Var);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        x97 x97Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new ig9(new t97(this, context, x97Var));
        }
        u97 u97Var = new u97(this, context, njc.t0, x97Var);
        u97Var.h6 = true;
        return new ig9(u97Var);
    }
}
