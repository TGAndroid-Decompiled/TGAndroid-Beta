package defpackage;

import android.content.Context;
import android.view.View;
public final class mi7 extends r5d {
    public final Context a;
    public final gj7 b;

    public mi7(gj7 gj7Var, Context context) {
        this.b = gj7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new aj7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((dj7) this.b.e.a.get(i)).a;
    }
}
