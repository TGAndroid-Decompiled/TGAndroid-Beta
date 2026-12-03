package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class s82 extends lc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final u82 f;

    public s82(u82 u82Var, Context context) {
        this.f = u82Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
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
        this.f.d0();
    }

    @Override
    public final void t(defpackage.pd9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s82.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View g69Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                g69Var = new View(context);
                g69Var.setTag(-33024);
            } else {
                g69Var = new View(context);
                g69Var.setLayoutParams(new bd9(-1, pl.M(56.0f)));
                g69Var.setTag(-33024);
            }
        } else {
            g69Var = new g69(this.f.c, context, false);
        }
        return new pd9(g69Var);
    }
}
