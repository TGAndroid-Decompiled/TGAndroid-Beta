package defpackage;

import android.text.Layout;
import android.view.View;
public final class nt9 implements bp7 {
    public final ot9 a;
    public final osb b;

    public nt9(ot9 ot9Var, osb osbVar) {
        this.a = ot9Var;
        this.b = osbVar;
    }

    @Override
    public final Layout a() {
        nsb nsbVar = this.b.b;
        if (nsbVar == null) {
            return null;
        }
        return nsbVar.a();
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
