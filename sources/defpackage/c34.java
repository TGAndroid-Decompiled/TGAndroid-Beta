package defpackage;

import android.content.Context;
import android.view.View;
public final class c34 extends r5d {
    public final boolean a;
    public final Context b;
    public final d44 c;

    public c34(d44 d44Var, boolean z, Context context) {
        this.c = d44Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        n34 n34Var = (n34) view;
        if (this.a) {
            i = 1;
        }
        n34Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        d44 d44Var = this.c;
        if (i == 1) {
            return new m34(d44Var, context);
        }
        return new s34(d44Var, context);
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
