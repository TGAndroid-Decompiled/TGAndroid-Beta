package defpackage;

import android.content.Context;
import android.view.View;
public final class b97 extends ooc {
    public final Context a;
    public final v97 b;

    public b97(v97 v97Var, Context context) {
        this.b = v97Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new p97(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((s97) this.b.e.a.get(i)).a;
    }
}
