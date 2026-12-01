package defpackage;

import android.text.Layout;
import android.view.View;
public final class pp9 implements em7 {
    public final qp9 a;
    public final wnb b;

    public pp9(qp9 qp9Var, wnb wnbVar) {
        this.a = qp9Var;
        this.b = wnbVar;
    }

    @Override
    public final Layout a() {
        vnb vnbVar = this.b.b;
        if (vnbVar == null) {
            return null;
        }
        return vnbVar.a();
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
