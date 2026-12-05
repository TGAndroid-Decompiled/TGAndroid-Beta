package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class k87 extends sd9 {
    public final Context c;
    public final rm0 d;
    public final m10 e;
    public final boolean f;
    public final a38 h;

    public k87(a38 a38Var, Context context, rm0 rm0Var, m10 m10Var, boolean z) {
        this.h = a38Var;
        this.c = context;
        this.d = rm0Var;
        this.e = m10Var;
        this.f = z;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.u0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.u0;
        return ((e97) arrayList.get((arrayList.size() - 1) - i)).U;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        boolean z2;
        w87 d;
        boolean z3;
        a38 a38Var = this.h;
        ArrayList arrayList = a38Var.u0;
        e97 e97Var = (e97) arrayList.get((arrayList.size() - 1) - i);
        View view = ue9Var.a;
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            z87 z87Var = a38Var.v0;
            if (z87Var != null && (d = z87Var.d(e97Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            z87 z87Var2 = a38Var.v0;
            if (z87Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ld2Var.z3(e97Var, z87Var2, z2, z, false, false);
        } else if (view instanceof em1) {
            ((em1) view).setMessageObject(e97Var);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        m87 m87Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new ue9(new i87(this, context, m87Var));
        }
        j87 j87Var = new j87(this, context, nic.t0, m87Var);
        j87Var.i6 = true;
        return new ue9(j87Var);
    }
}
