package defpackage;

import android.content.Context;
import android.view.View;
public final class by3 extends noc {
    public final boolean a;
    public final Context b;
    public final cz3 c;

    public by3(cz3 cz3Var, boolean z, Context context) {
        this.c = cz3Var;
        this.a = z;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        my3 my3Var = (my3) view;
        if (this.a) {
            i = 1;
        }
        my3Var.a(i);
    }

    @Override
    public final View d(int i) {
        Context context = this.b;
        cz3 cz3Var = this.c;
        if (i == 1) {
            return new ly3(cz3Var, context);
        }
        return new ry3(cz3Var, context);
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
