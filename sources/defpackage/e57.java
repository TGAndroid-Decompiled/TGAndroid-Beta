package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class e57 extends k99 {
    public final Context c;
    public final tl0 d;
    public final n00 e;
    public final boolean f;
    public final ry7 h;

    public e57(ry7 ry7Var, Context context, tl0 tl0Var, n00 n00Var, boolean z) {
        this.h = ry7Var;
        this.c = context;
        this.d = tl0Var;
        this.e = n00Var;
        this.f = z;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((y57) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        q57 d;
        boolean z3;
        ry7 ry7Var = this.h;
        ArrayList arrayList = ry7Var.u0;
        y57 y57Var = (y57) arrayList.get((arrayList.size() - 1) - i);
        View view = na9Var.a;
        if (view instanceof ec2) {
            ec2 ec2Var = (ec2) view;
            t57 t57Var = ry7Var.v0;
            if (t57Var != null && (d = t57Var.d(y57Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            t57 t57Var2 = ry7Var.v0;
            if (t57Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ec2Var.z3(y57Var, t57Var2, z2, z, false, false);
        } else if (view instanceof fl1) {
            ((fl1) view).setMessageObject(y57Var);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        g57 g57Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new na9(new c57(this, context, g57Var));
        }
        d57 d57Var = new d57(this, context, pdc.t0, g57Var);
        d57Var.f6 = true;
        return new na9(d57Var);
    }
}
