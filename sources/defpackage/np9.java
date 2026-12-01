package defpackage;

import android.text.Layout;
import android.view.View;
public final class np9 implements em7 {
    public final op9 a;
    public final vnb b;

    public np9(op9 op9Var, vnb vnbVar) {
        this.a = op9Var;
        this.b = vnbVar;
    }

    @Override
    public final Layout a() {
        unb unbVar = this.b.b;
        if (unbVar == null) {
            return null;
        }
        return unbVar.a();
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
