package defpackage;

import android.text.Layout;
import android.view.View;
public final class fq9 implements um7 {
    public final gq9 a;
    public final pob b;

    public fq9(gq9 gq9Var, pob pobVar) {
        this.a = gq9Var;
        this.b = pobVar;
    }

    @Override
    public final Layout a() {
        oob oobVar = this.b.b;
        if (oobVar == null) {
            return null;
        }
        return oobVar.a();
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
