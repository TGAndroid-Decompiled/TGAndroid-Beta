package defpackage;

import android.text.Layout;
import android.view.View;
public final class rt9 implements fp7 {
    public final st9 a;
    public final ysb b;

    public rt9(st9 st9Var, ysb ysbVar) {
        this.a = st9Var;
        this.b = ysbVar;
    }

    @Override
    public final Layout a() {
        xsb xsbVar = this.b.b;
        if (xsbVar == null) {
            return null;
        }
        return xsbVar.a();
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
