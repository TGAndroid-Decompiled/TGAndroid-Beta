package defpackage;

import android.text.Layout;
import android.view.View;
public final class ps9 implements so7 {
    public final qs9 a;
    public final grb b;

    public ps9(qs9 qs9Var, grb grbVar) {
        this.a = qs9Var;
        this.b = grbVar;
    }

    @Override
    public final Layout a() {
        frb frbVar = this.b.b;
        if (frbVar == null) {
            return null;
        }
        return frbVar.a();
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
