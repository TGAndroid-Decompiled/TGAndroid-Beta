package defpackage;

import android.view.View;
public final class ge3 implements yj6, rm9, mm9 {
    public final byte a;
    public final Object b;

    public ge3(pk pkVar, int i, qv8 qv8Var, qv8 qv8Var2) {
        this.b = pkVar;
        this.a = i;
    }

    @Override
    public final boolean d(int i, View view) {
        gk9 gk9Var;
        hk9 hk9Var = (hk9) this.b;
        if (this.a == 5 || (gk9Var = hk9Var.k0) == null || !(view instanceof fk9)) {
            return false;
        }
        gk9Var.z(hk9Var, ((fk9) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        qk qkVar = (qk) obj;
        qkVar.getClass();
        qkVar.x((pk) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((k6b) this.b).a.H1(this.a);
    }

    public ge3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
