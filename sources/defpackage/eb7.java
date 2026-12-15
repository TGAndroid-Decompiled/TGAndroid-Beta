package defpackage;

import android.content.Context;
import android.view.View;
public final class eb7 extends nsc {
    public final Context a;
    public final yb7 b;

    public eb7(yb7 yb7Var, Context context) {
        this.b = yb7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new sb7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((vb7) this.b.e.a.get(i)).a;
    }
}
