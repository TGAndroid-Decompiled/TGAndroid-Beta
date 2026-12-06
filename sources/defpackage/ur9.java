package defpackage;

import android.text.Layout;
import android.view.View;
public final class ur9 implements ln7 {
    public final vr9 a;
    public final kqb b;

    public ur9(vr9 vr9Var, kqb kqbVar) {
        this.a = vr9Var;
        this.b = kqbVar;
    }

    @Override
    public final Layout a() {
        jqb jqbVar = this.b.b;
        if (jqbVar == null) {
            return null;
        }
        return jqbVar.a();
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
