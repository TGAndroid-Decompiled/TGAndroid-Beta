package defpackage;

import java.util.Iterator;
public final class cx9 extends dx9 implements Iterator {
    public bx9 a;
    public boolean b = true;
    public final ex9 c;

    public cx9(ex9 ex9Var) {
        this.c = ex9Var;
    }

    @Override
    public final void a(bx9 bx9Var) {
        boolean z;
        bx9 bx9Var2 = this.a;
        if (bx9Var == bx9Var2) {
            bx9 bx9Var3 = bx9Var2.d;
            this.a = bx9Var3;
            if (bx9Var3 == null) {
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
        bx9 bx9Var = this.a;
        if (bx9Var != null && bx9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        bx9 bx9Var;
        if (this.b) {
            this.b = false;
            bx9 bx9Var2 = this.c.a;
            this.a = bx9Var2;
            return bx9Var2;
        }
        bx9 bx9Var3 = this.a;
        if (bx9Var3 != null) {
            bx9Var = bx9Var3.c;
        } else {
            bx9Var = null;
        }
        this.a = bx9Var;
        return bx9Var;
    }
}
