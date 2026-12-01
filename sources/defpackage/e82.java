package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class e82 extends sb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final g82 f;

    public e82(g82 g82Var, Context context) {
        this.f = g82Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 0) {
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
    public final void t(defpackage.yc9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e82.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View m59Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                m59Var = new View(context);
                m59Var.setTag(-33024);
            } else {
                m59Var = new View(context);
                m59Var.setLayoutParams(new kc9(-1, gl.M(56.0f)));
                m59Var.setTag(-33024);
            }
        } else {
            m59Var = new m59(this.f.c, context, false);
        }
        return new yc9(m59Var);
    }
}
