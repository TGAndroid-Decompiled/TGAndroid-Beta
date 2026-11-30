package defpackage;

import android.content.Context;
import android.view.View;
public final class gw3 extends elc {
    public final boolean a;
    public final Context b;
    public final ix3 c;

    public gw3(ix3 ix3Var, boolean z, Context context) {
        this.c = ix3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        rw3 rw3Var = (rw3) view;
        if (this.a) {
            i = 1;
        }
        rw3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        ix3 ix3Var = this.c;
        if (i == 1) {
            return new qw3(ix3Var, context);
        }
        return new xw3(ix3Var, context);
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
