package defpackage;

import android.content.Context;
import android.view.View;
public final class fy3 extends mrf {
    public final boolean a;
    public final Context b;
    public final fz3 c;

    public fy3(fz3 fz3Var, boolean z, Context context) {
        this.c = fz3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        py3 py3Var = (py3) view;
        if (this.a) {
            i = 1;
        }
        py3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        fz3 fz3Var = this.c;
        if (i == 1) {
            return new oy3(fz3Var, context);
        }
        return new uy3(fz3Var, context);
    }

    @Override
    public final int e() {
        if (this.a) {
            return 1;
        }
        return 3;
    }

    @Override
    public final int h(int i) {
        if (i != 0 && i != 1) {
            return 1;
        }
        return 0;
    }
}
