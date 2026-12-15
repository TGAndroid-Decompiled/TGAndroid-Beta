package defpackage;

import android.content.Context;
import android.view.View;
public final class kb7 extends zsc {
    public final Context a;
    public final fc7 b;

    public kb7(fc7 fc7Var, Context context) {
        this.b = fc7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new zb7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((cc7) this.b.e.a.get(i)).a;
    }
}
