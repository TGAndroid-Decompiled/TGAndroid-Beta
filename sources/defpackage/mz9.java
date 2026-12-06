package defpackage;

import java.util.Iterator;
public final class mz9 extends pz9 implements Iterator {
    public nz9 a;
    public nz9 b;
    public final byte c;

    public mz9(nz9 nz9Var, nz9 nz9Var2, byte b) {
        this.c = b;
        this.a = nz9Var2;
        this.b = nz9Var;
    }

    @Override
    public final void a(nz9 nz9Var) {
        nz9 nz9Var2;
        nz9 nz9Var3 = this.a;
        nz9 nz9Var4 = null;
        if (nz9Var3 == nz9Var && nz9Var == this.b) {
            this.b = null;
            this.a = null;
            nz9Var3 = null;
        }
        nz9 nz9Var5 = nz9Var3;
        if (nz9Var3 == nz9Var) {
            switch (this.c) {
                case 0:
                    nz9Var2 = nz9Var3.d;
                    break;
                default:
                    nz9Var2 = nz9Var3.c;
                    break;
            }
            nz9Var5 = nz9Var2;
            this.a = nz9Var5;
        }
        nz9 nz9Var6 = this.b;
        if (nz9Var6 == nz9Var) {
            if (nz9Var6 != nz9Var5 && nz9Var5 != null) {
                nz9Var4 = b(nz9Var6);
            }
            this.b = nz9Var4;
        }
    }

    public final nz9 b(nz9 nz9Var) {
        switch (this.c) {
            case 0:
                return nz9Var.c;
            default:
                return nz9Var.d;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        nz9 nz9Var;
        nz9 nz9Var2 = this.b;
        nz9 nz9Var3 = this.a;
        if (nz9Var2 != nz9Var3 && nz9Var3 != null) {
            nz9Var = b(nz9Var2);
        } else {
            nz9Var = null;
        }
        this.b = nz9Var;
        return nz9Var2;
    }
}
