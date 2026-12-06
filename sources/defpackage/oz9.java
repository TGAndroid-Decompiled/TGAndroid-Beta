package defpackage;

import java.util.Iterator;
public final class oz9 extends pz9 implements Iterator {
    public nz9 a;
    public boolean b = true;
    public final qz9 c;

    public oz9(qz9 qz9Var) {
        this.c = qz9Var;
    }

    @Override
    public final void a(nz9 nz9Var) {
        boolean z;
        nz9 nz9Var2 = this.a;
        if (nz9Var == nz9Var2) {
            nz9 nz9Var3 = nz9Var2.d;
            this.a = nz9Var3;
            if (nz9Var3 == null) {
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
        nz9 nz9Var = this.a;
        if (nz9Var != null && nz9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        nz9 nz9Var;
        if (this.b) {
            this.b = false;
            nz9 nz9Var2 = this.c.a;
            this.a = nz9Var2;
            return nz9Var2;
        }
        nz9 nz9Var3 = this.a;
        if (nz9Var3 != null) {
            nz9Var = nz9Var3.c;
        } else {
            nz9Var = null;
        }
        this.a = nz9Var;
        return nz9Var;
    }
}
