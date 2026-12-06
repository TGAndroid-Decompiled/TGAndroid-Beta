package defpackage;

import android.content.Context;
import android.view.View;
public final class hy3 extends kqc {
    public final boolean a;
    public final Context b;
    public final iz3 c;

    public hy3(iz3 iz3Var, boolean z, Context context) {
        this.c = iz3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        sy3 sy3Var = (sy3) view;
        if (this.a) {
            i = 1;
        }
        sy3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        iz3 iz3Var = this.c;
        if (i == 1) {
            return new ry3(iz3Var, context);
        }
        return new xy3(iz3Var, context);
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
