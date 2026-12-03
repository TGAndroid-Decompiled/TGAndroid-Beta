package defpackage;

import android.text.Layout;
import android.view.View;
public final class eq9 implements tm7 {
    public final fq9 a;
    public final oob b;

    public eq9(fq9 fq9Var, oob oobVar) {
        this.a = fq9Var;
        this.b = oobVar;
    }

    @Override
    public final Layout a() {
        nob nobVar = this.b.b;
        if (nobVar == null) {
            return null;
        }
        return nobVar.a();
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
