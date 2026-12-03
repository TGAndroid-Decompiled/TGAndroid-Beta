package defpackage;

import android.content.Context;
import android.view.View;
public final class c97 extends ooc {
    public final Context a;
    public final w97 b;

    public c97(w97 w97Var, Context context) {
        this.b = w97Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new q97(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((t97) this.b.e.a.get(i)).a;
    }
}
