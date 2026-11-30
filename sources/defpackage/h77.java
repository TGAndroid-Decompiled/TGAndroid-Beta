package defpackage;

import android.content.Context;
import android.view.View;
public final class h77 extends mmc {
    public final Context a;
    public final b87 b;

    public h77(b87 b87Var, Context context) {
        this.b = b87Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new v77(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((y77) this.b.e.a.get(i)).a;
    }
}
