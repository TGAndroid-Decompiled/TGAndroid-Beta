package defpackage;

import android.text.Layout;
import android.view.View;
public final class ko9 implements el7 {
    public final lo9 a;
    public final pmb b;

    public ko9(lo9 lo9Var, pmb pmbVar) {
        this.a = lo9Var;
        this.b = pmbVar;
    }

    @Override
    public final Layout a() {
        omb ombVar = this.b.b;
        if (ombVar == null) {
            return null;
        }
        return ombVar.a();
    }

    @Override
    public final boolean e() {
        return this.a.N;
    }

    @Override
    public final View f() {
        return null;
    }

    @Override
    public final String g() {
        return this.a.M;
    }
}
