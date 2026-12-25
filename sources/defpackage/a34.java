package defpackage;

import android.content.Context;
import android.view.View;
public final class a34 extends g4d {
    public final boolean a;
    public final Context b;
    public final b44 c;

    public a34(b44 b44Var, boolean z, Context context) {
        this.c = b44Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        l34 l34Var = (l34) view;
        if (this.a) {
            i = 1;
        }
        l34Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        b44 b44Var = this.c;
        if (i == 1) {
            return new k34(b44Var, context);
        }
        return new q34(b44Var, context);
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
