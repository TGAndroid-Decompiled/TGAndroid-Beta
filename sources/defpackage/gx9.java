package defpackage;

import java.util.Iterator;
public final class gx9 extends hx9 implements Iterator {
    public fx9 a;
    public boolean b = true;
    public final ix9 c;

    public gx9(ix9 ix9Var) {
        this.c = ix9Var;
    }

    @Override
    public final void a(fx9 fx9Var) {
        boolean z;
        fx9 fx9Var2 = this.a;
        if (fx9Var == fx9Var2) {
            fx9 fx9Var3 = fx9Var2.d;
            this.a = fx9Var3;
            if (fx9Var3 == null) {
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
        fx9 fx9Var = this.a;
        if (fx9Var != null && fx9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        fx9 fx9Var;
        if (this.b) {
            this.b = false;
            fx9 fx9Var2 = this.c.a;
            this.a = fx9Var2;
            return fx9Var2;
        }
        fx9 fx9Var3 = this.a;
        if (fx9Var3 != null) {
            fx9Var = fx9Var3.c;
        } else {
            fx9Var = null;
        }
        this.a = fx9Var;
        return fx9Var;
    }
}
