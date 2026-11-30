package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class k72 extends qa9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final m72 f;

    public k72(m72 m72Var, Context context) {
        this.f = m72Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == b() - 1) {
            return 2;
        }
        return 0;
    }

    @Override
    public final void f() {
        super.f();
        this.f.P();
    }

    @Override
    public final void t(defpackage.ub9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k72.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View k49Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                k49Var = new View(context);
                k49Var.setTag(-33024);
            } else {
                k49Var = new View(context);
                k49Var.setLayoutParams(new gb9(-1, hl.M(56.0f)));
                k49Var.setTag(-33024);
            }
        } else {
            k49Var = new k49(this.f.a, context, false);
        }
        return new ub9(k49Var);
    }
}
