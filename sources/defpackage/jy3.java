package defpackage;

import android.content.Context;
import android.view.View;
public final class jy3 extends uqc {
    public final boolean a;
    public final Context b;
    public final kz3 c;

    public jy3(kz3 kz3Var, boolean z, Context context) {
        this.c = kz3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        uy3 uy3Var = (uy3) view;
        if (this.a) {
            i = 1;
        }
        uy3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        kz3 kz3Var = this.c;
        if (i == 1) {
            return new ty3(kz3Var, context);
        }
        return new zy3(kz3Var, context);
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
