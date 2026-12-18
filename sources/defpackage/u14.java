package defpackage;

import android.content.Context;
import android.view.View;
public final class u14 extends h3d {
    public final boolean a;
    public final Context b;
    public final v24 c;

    public u14(v24 v24Var, boolean z, Context context) {
        this.c = v24Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        f24 f24Var = (f24) view;
        if (this.a) {
            i = 1;
        }
        f24Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        v24 v24Var = this.c;
        if (i == 1) {
            return new e24(v24Var, context);
        }
        return new k24(v24Var, context);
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
