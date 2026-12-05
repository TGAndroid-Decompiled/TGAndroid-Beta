package defpackage;

import android.text.Layout;
import android.view.View;
public final class jr9 implements fn7 {
    public final kr9 a;
    public final cqb b;

    public jr9(kr9 kr9Var, cqb cqbVar) {
        this.a = kr9Var;
        this.b = cqbVar;
    }

    @Override
    public final Layout a() {
        bqb bqbVar = this.b.b;
        if (bqbVar == null) {
            return null;
        }
        return bqbVar.a();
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
