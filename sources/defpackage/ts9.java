package defpackage;

import android.text.Layout;
import android.view.View;
public final class ts9 implements fp7 {
    public final us9 a;
    public final aee b;

    public ts9(us9 us9Var, aee aeeVar) {
        this.a = us9Var;
        this.b = aeeVar;
    }

    @Override
    public final Layout a() {
        zde zdeVar = this.b.b;
        if (zdeVar == null) {
            return null;
        }
        return zdeVar.a();
    }

    @Override
    public final boolean e() {
        return this.a.Q;
    }

    @Override
    public final View f() {
        return null;
    }

    @Override
    public final String g() {
        return this.a.P;
    }
}
