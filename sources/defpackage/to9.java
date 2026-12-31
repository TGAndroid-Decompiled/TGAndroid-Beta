package defpackage;

import android.text.Layout;
import android.view.View;
public final class to9 implements em7 {
    public final uo9 a;
    public final zpe b;

    public to9(uo9 uo9Var, zpe zpeVar) {
        this.a = uo9Var;
        this.b = zpeVar;
    }

    @Override
    public final Layout a() {
        ype ypeVar = this.b.b;
        if (ypeVar == null) {
            return null;
        }
        return ypeVar.a();
    }

    @Override
    public final boolean e() {
        return this.a.Q;
    }

    @Override
    public final View f() {
        return null;
    }

    @Override
    public final String g() {
        return this.a.P;
    }
}
