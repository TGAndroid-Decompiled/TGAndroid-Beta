package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class i97 extends xe9 {
    public final Context c;
    public final cn0 d;
    public final v10 e;
    public final boolean f;
    public final c48 h;

    public i97(c48 c48Var, Context context, cn0 cn0Var, v10 v10Var, boolean z) {
        this.h = c48Var;
        this.c = context;
        this.d = cn0Var;
        this.e = v10Var;
        this.f = z;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((ca7) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        boolean z2;
        u97 d;
        boolean z3;
        c48 c48Var = this.h;
        ArrayList arrayList = c48Var.u0;
        ca7 ca7Var = (ca7) arrayList.get((arrayList.size() - 1) - i);
        View view = zf9Var.a;
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            x97 x97Var = c48Var.v0;
            if (x97Var != null && (d = x97Var.d(ca7Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            x97 x97Var2 = c48Var.v0;
            if (x97Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            td2Var.A3(ca7Var, x97Var2, z2, z, false, false);
        } else if (view instanceof mm1) {
            ((mm1) view).setMessageObject(ca7Var);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        k97 k97Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new zf9(new g97(this, context, k97Var));
        }
        h97 h97Var = new h97(this, context, djc.t0, k97Var);
        h97Var.h6 = true;
        return new zf9(h97Var);
    }
}
