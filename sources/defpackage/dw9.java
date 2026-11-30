package defpackage;

import java.util.Iterator;
public final class dw9 extends ew9 implements Iterator {
    public cw9 a;
    public boolean b = true;
    public final fw9 c;

    public dw9(fw9 fw9Var) {
        this.c = fw9Var;
    }

    @Override
    public final void a(cw9 cw9Var) {
        boolean z;
        cw9 cw9Var2 = this.a;
        if (cw9Var == cw9Var2) {
            cw9 cw9Var3 = cw9Var2.d;
            this.a = cw9Var3;
            if (cw9Var3 == null) {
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
        cw9 cw9Var = this.a;
        if (cw9Var != null && cw9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        cw9 cw9Var;
        if (this.b) {
            this.b = false;
            cw9 cw9Var2 = this.c.a;
            this.a = cw9Var2;
            return cw9Var2;
        }
        cw9 cw9Var3 = this.a;
        if (cw9Var3 != null) {
            cw9Var = cw9Var3.c;
        } else {
            cw9Var = null;
        }
        this.a = cw9Var;
        return cw9Var;
    }
}
