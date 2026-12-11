package defpackage;

import android.view.View;
public final class ic3 implements td6, oe9, je9 {
    public final byte a;
    public final Object b;

    public ic3(nk nkVar, int i, tn8 tn8Var, tn8 tn8Var2) {
        this.b = nkVar;
        this.a = i;
    }

    @Override
    public final boolean d(int i, View view) {
        dc9 dc9Var;
        ec9 ec9Var = (ec9) this.b;
        if (this.a == 5 || (dc9Var = ec9Var.h0) == null || !(view instanceof cc9)) {
            return false;
        }
        dc9Var.l(ec9Var, ((cc9) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        ok okVar = (ok) obj;
        okVar.getClass();
        okVar.y((nk) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((zwa) this.b).a.H1(this.a);
    }

    public ic3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
