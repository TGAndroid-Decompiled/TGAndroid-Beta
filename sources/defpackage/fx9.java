package defpackage;

import java.util.Iterator;
public final class fx9 extends gx9 implements Iterator {
    public ex9 a;
    public boolean b = true;
    public final hx9 c;

    public fx9(hx9 hx9Var) {
        this.c = hx9Var;
    }

    @Override
    public final void a(ex9 ex9Var) {
        boolean z;
        ex9 ex9Var2 = this.a;
        if (ex9Var == ex9Var2) {
            ex9 ex9Var3 = ex9Var2.d;
            this.a = ex9Var3;
            if (ex9Var3 == null) {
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
        ex9 ex9Var = this.a;
        if (ex9Var != null && ex9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        ex9 ex9Var;
        if (this.b) {
            this.b = false;
            ex9 ex9Var2 = this.c.a;
            this.a = ex9Var2;
            return ex9Var2;
        }
        ex9 ex9Var3 = this.a;
        if (ex9Var3 != null) {
            ex9Var = ex9Var3.c;
        } else {
            ex9Var = null;
        }
        this.a = ex9Var;
        return ex9Var;
    }
}
