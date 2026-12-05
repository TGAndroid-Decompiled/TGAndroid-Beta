package defpackage;

import java.util.Iterator;
public final class dz9 extends ez9 implements Iterator {
    public cz9 a;
    public boolean b = true;
    public final fz9 c;

    public dz9(fz9 fz9Var) {
        this.c = fz9Var;
    }

    @Override
    public final void a(cz9 cz9Var) {
        boolean z;
        cz9 cz9Var2 = this.a;
        if (cz9Var == cz9Var2) {
            cz9 cz9Var3 = cz9Var2.d;
            this.a = cz9Var3;
            if (cz9Var3 == null) {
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
        cz9 cz9Var = this.a;
        if (cz9Var != null && cz9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        cz9 cz9Var;
        if (this.b) {
            this.b = false;
            cz9 cz9Var2 = this.c.a;
            this.a = cz9Var2;
            return cz9Var2;
        }
        cz9 cz9Var3 = this.a;
        if (cz9Var3 != null) {
            cz9Var = cz9Var3.c;
        } else {
            cz9Var = null;
        }
        this.a = cz9Var;
        return cz9Var;
    }
}
