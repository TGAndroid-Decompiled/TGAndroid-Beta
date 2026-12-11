package defpackage;

import android.text.Layout;
import android.view.View;
public final class is9 implements fo7 {
    public final js9 a;
    public final crb b;

    public is9(js9 js9Var, crb crbVar) {
        this.a = js9Var;
        this.b = crbVar;
    }

    @Override
    public final Layout a() {
        brb brbVar = this.b.b;
        if (brbVar == null) {
            return null;
        }
        return brbVar.a();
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
