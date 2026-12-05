package defpackage;

import java.util.Iterator;
public final class bz9 extends ez9 implements Iterator {
    public cz9 a;
    public cz9 b;
    public final byte c;

    public bz9(cz9 cz9Var, cz9 cz9Var2, byte b) {
        this.c = b;
        this.a = cz9Var2;
        this.b = cz9Var;
    }

    @Override
    public final void a(cz9 cz9Var) {
        cz9 cz9Var2;
        cz9 cz9Var3 = this.a;
        cz9 cz9Var4 = null;
        if (cz9Var3 == cz9Var && cz9Var == this.b) {
            this.b = null;
            this.a = null;
            cz9Var3 = null;
        }
        cz9 cz9Var5 = cz9Var3;
        if (cz9Var3 == cz9Var) {
            switch (this.c) {
                case 0:
                    cz9Var2 = cz9Var3.d;
                    break;
                default:
                    cz9Var2 = cz9Var3.c;
                    break;
            }
            cz9Var5 = cz9Var2;
            this.a = cz9Var5;
        }
        cz9 cz9Var6 = this.b;
        if (cz9Var6 == cz9Var) {
            if (cz9Var6 != cz9Var5 && cz9Var5 != null) {
                cz9Var4 = b(cz9Var6);
            }
            this.b = cz9Var4;
        }
    }

    public final cz9 b(cz9 cz9Var) {
        switch (this.c) {
            case 0:
                return cz9Var.c;
            default:
                return cz9Var.d;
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
        cz9 cz9Var;
        cz9 cz9Var2 = this.b;
        cz9 cz9Var3 = this.a;
        if (cz9Var2 != cz9Var3 && cz9Var3 != null) {
            cz9Var = b(cz9Var2);
        } else {
            cz9Var = null;
        }
        this.b = cz9Var;
        return cz9Var2;
    }
}
