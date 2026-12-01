package defpackage;

import android.content.Context;
import android.view.View;
public final class hx3 extends pnc {
    public final boolean a;
    public final Context b;
    public final jy3 c;

    public hx3(jy3 jy3Var, boolean z, Context context) {
        this.c = jy3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        tx3 tx3Var = (tx3) view;
        if (this.a) {
            i = 1;
        }
        tx3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        jy3 jy3Var = this.c;
        if (i == 1) {
            return new sx3(jy3Var, context);
        }
        return new yx3(jy3Var, context);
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
