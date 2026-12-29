package defpackage;

import android.view.View;
public final class gc3 implements af6, sg9, ng9 {
    public final byte a;
    public final Object b;

    public gc3(al alVar, int i, gq8 gq8Var, gq8 gq8Var2) {
        this.b = alVar;
        this.a = i;
    }

    @Override
    public final boolean f(int i, View view) {
        me9 me9Var;
        ne9 ne9Var = (ne9) this.b;
        if (this.a == 5 || (me9Var = ne9Var.k0) == null || !(view instanceof le9)) {
            return false;
        }
        me9Var.B(ne9Var, ((le9) view).e, true, false);
        return true;
    }

    @Override
    public final void invoke(Object obj) {
        bl blVar = (bl) obj;
        blVar.getClass();
        blVar.w((al) this.b, this.a);
    }

    @Override
    public final int run() {
        return ((sya) this.b).a.J1(this.a);
    }

    public gc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
