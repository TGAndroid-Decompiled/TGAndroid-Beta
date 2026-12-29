package defpackage;

import android.text.Layout;
import android.view.View;
public final class lu9 implements kq7 {
    public final mu9 a;
    public final wge b;

    public lu9(mu9 mu9Var, wge wgeVar) {
        this.a = mu9Var;
        this.b = wgeVar;
    }

    @Override
    public final Layout a() {
        vge vgeVar = this.b.b;
        if (vgeVar == null) {
            return null;
        }
        return vgeVar.a();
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
