package defpackage;

import android.content.Context;
import android.view.View;
public final class mc7 extends gwc {
    public final Context a;
    public final hd7 b;

    public mc7(hd7 hd7Var, Context context) {
        this.b = hd7Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new bd7(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((ed7) this.b.e.a.get(i)).a;
    }
}
