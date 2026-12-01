package defpackage;

import android.text.Layout;
import android.view.View;
public final class kp9 implements dm7 {
    public final lp9 a;
    public final snb b;

    public kp9(lp9 lp9Var, snb snbVar) {
        this.a = lp9Var;
        this.b = snbVar;
    }

    @Override
    public final Layout a() {
        rnb rnbVar = this.b.b;
        if (rnbVar == null) {
            return null;
        }
        return rnbVar.a();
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
