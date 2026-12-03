package defpackage;

import android.content.Context;
import android.view.View;
public final class cy3 extends ooc {
    public final boolean a;
    public final Context b;
    public final dz3 c;

    public cy3(dz3 dz3Var, boolean z, Context context) {
        this.c = dz3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        ny3 ny3Var = (ny3) view;
        if (this.a) {
            i = 1;
        }
        ny3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        dz3 dz3Var = this.c;
        if (i == 1) {
            return new my3(dz3Var, context);
        }
        return new sy3(dz3Var, context);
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
