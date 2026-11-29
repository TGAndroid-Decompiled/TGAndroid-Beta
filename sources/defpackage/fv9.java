package defpackage;

import java.util.Iterator;
public final class fv9 extends gv9 implements Iterator {
    public ev9 a;
    public boolean b = true;
    public final hv9 c;

    public fv9(hv9 hv9Var) {
        this.c = hv9Var;
    }

    @Override
    public final void a(ev9 ev9Var) {
        boolean z;
        ev9 ev9Var2 = this.a;
        if (ev9Var == ev9Var2) {
            ev9 ev9Var3 = ev9Var2.d;
            this.a = ev9Var3;
            if (ev9Var3 == null) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b) {
            if (this.c.a != null) {
                return true;
            }
            return false;
        }
        ev9 ev9Var = this.a;
        if (ev9Var != null && ev9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        ev9 ev9Var;
        if (this.b) {
            this.b = false;
            ev9 ev9Var2 = this.c.a;
            this.a = ev9Var2;
            return ev9Var2;
        }
        ev9 ev9Var3 = this.a;
        if (ev9Var3 != null) {
            ev9Var = ev9Var3.c;
        } else {
            ev9Var = null;
        }
        this.a = ev9Var;
        return ev9Var;
    }
}
