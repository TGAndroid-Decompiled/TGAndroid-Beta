package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class q87 extends be9 {
    public final Context c;
    public final wm0 d;
    public final r10 e;
    public final boolean f;
    public final h38 h;

    public q87(h38 h38Var, Context context, wm0 wm0Var, r10 r10Var, boolean z) {
        this.h = h38Var;
        this.c = context;
        this.d = wm0Var;
        this.e = r10Var;
        this.f = z;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((k97) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        boolean z2;
        c97 d;
        boolean z3;
        h38 h38Var = this.h;
        ArrayList arrayList = h38Var.u0;
        k97 k97Var = (k97) arrayList.get((arrayList.size() - 1) - i);
        View view = ef9Var.a;
        if (view instanceof qd2) {
            qd2 qd2Var = (qd2) view;
            f97 f97Var = h38Var.v0;
            if (f97Var != null && (d = f97Var.d(k97Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            f97 f97Var2 = h38Var.v0;
            if (f97Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            qd2Var.w3(k97Var, f97Var2, z2, z, false, false);
        } else if (view instanceof km1) {
            ((km1) view).setMessageObject(k97Var);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        s87 s87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new ef9(new o87(this, context, s87Var));
        }
        p87 p87Var = new p87(this, context, uic.t0, s87Var);
        p87Var.h6 = true;
        return new ef9(p87Var);
    }
}
