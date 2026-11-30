package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class g67 extends qa9 {
    public final Context c;
    public final tl0 d;
    public final n00 e;
    public final boolean f;
    public final yz7 h;

    public g67(yz7 yz7Var, Context context, tl0 tl0Var, n00 n00Var, boolean z) {
        this.h = yz7Var;
        this.c = context;
        this.d = tl0Var;
        this.e = n00Var;
        this.f = z;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((a77) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        boolean z2;
        s67 d;
        boolean z3;
        yz7 yz7Var = this.h;
        ArrayList arrayList = yz7Var.u0;
        a77 a77Var = (a77) arrayList.get((arrayList.size() - 1) - i);
        View view = ub9Var.a;
        if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            v67 v67Var = yz7Var.v0;
            if (v67Var != null && (d = v67Var.d(a77Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            v67 v67Var2 = yz7Var.v0;
            if (v67Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            fc2Var.z3(a77Var, v67Var2, z2, z, false, false);
        } else if (view instanceof fl1) {
            ((fl1) view).setMessageObject(a77Var);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        i67 i67Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new ub9(new e67(this, context, i67Var));
        }
        f67 f67Var = new f67(this, context, wec.t0, i67Var);
        f67Var.f6 = true;
        return new ub9(f67Var);
    }
}
