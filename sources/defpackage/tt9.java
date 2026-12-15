package defpackage;

import android.text.Layout;
import android.view.View;
public final class tt9 implements hp7 {
    public final ut9 a;
    public final btb b;

    public tt9(ut9 ut9Var, btb btbVar) {
        this.a = ut9Var;
        this.b = btbVar;
    }

    @Override
    public final Layout a() {
        atb atbVar = this.b.b;
        if (atbVar == null) {
            return null;
        }
        return atbVar.a();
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
