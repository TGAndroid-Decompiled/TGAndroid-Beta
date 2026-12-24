package defpackage;

import android.text.Layout;
import android.view.View;
public final class ov9 implements jq7 {
    public final pv9 a;
    public final hvb b;

    public ov9(pv9 pv9Var, hvb hvbVar) {
        this.a = pv9Var;
        this.b = hvbVar;
    }

    @Override
    public final Layout a() {
        gvb gvbVar = this.b.b;
        if (gvbVar == null) {
            return null;
        }
        return gvbVar.a();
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
