package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class j72 extends k99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final l72 f;

    public j72(l72 l72Var, Context context) {
        this.f = l72Var;
        this.c = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 0) {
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
    public final void t(defpackage.na9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j72.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View e39Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                e39Var = new View(context);
                e39Var.setTag(-33024);
            } else {
                e39Var = new View(context);
                e39Var.setLayoutParams(new z99(-1, gl.M(56.0f)));
                e39Var.setTag(-33024);
            }
        } else {
            e39Var = new e39(this.f.a, context, false);
        }
        return new na9(e39Var);
    }
}
