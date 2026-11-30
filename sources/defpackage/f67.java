package defpackage;

import android.content.Context;
import android.view.View;
public final class f67 extends elc {
    public final Context a;
    public final z67 b;

    public f67(z67 z67Var, Context context) {
        this.b = z67Var;
        this.a = context;
    }

    @Override
    public final View d(int i) {
        return new t67(this.b, this.a, i);
    }

    @Override
    public final int e() {
        return this.b.e.a.size();
    }

    @Override
    public final int h(int i) {
        return ((w67) this.b.e.a.get(i)).a;
    }
}
