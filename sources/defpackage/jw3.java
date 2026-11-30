package defpackage;

import android.content.Context;
import android.view.View;
public final class jw3 extends mmc {
    public final boolean a;
    public final Context b;
    public final lx3 c;

    public jw3(lx3 lx3Var, boolean z, Context context) {
        this.c = lx3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        uw3 uw3Var = (uw3) view;
        if (this.a) {
            i = 1;
        }
        uw3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        lx3 lx3Var = this.c;
        if (i == 1) {
            return new tw3(lx3Var, context);
        }
        return new ax3(lx3Var, context);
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
