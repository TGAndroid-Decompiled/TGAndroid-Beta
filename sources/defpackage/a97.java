package defpackage;

import android.content.Context;
import android.view.View;
public final class a97 extends noc {
    public final Context a;
    public final u97 b;

    public a97(u97 u97Var, Context context) {
        this.b = u97Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new o97(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((r97) this.b.e.a.get(i)).a;
    }
}
