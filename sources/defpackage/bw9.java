package defpackage;

import java.util.Iterator;
public final class bw9 extends ew9 implements Iterator {
    public cw9 a;
    public cw9 b;
    public final byte c;

    public bw9(cw9 cw9Var, cw9 cw9Var2, byte b) {
        this.c = b;
        this.a = cw9Var2;
        this.b = cw9Var;
    }

    @Override
    public final void a(cw9 cw9Var) {
        cw9 cw9Var2;
        cw9 cw9Var3 = this.a;
        cw9 cw9Var4 = null;
        if (cw9Var3 == cw9Var && cw9Var == this.b) {
            this.b = null;
            this.a = null;
            cw9Var3 = null;
        }
        cw9 cw9Var5 = cw9Var3;
        if (cw9Var3 == cw9Var) {
            switch (this.c) {
                case 0:
                    cw9Var2 = cw9Var3.d;
                    break;
                default:
                    cw9Var2 = cw9Var3.c;
                    break;
            }
            cw9Var5 = cw9Var2;
            this.a = cw9Var5;
        }
        cw9 cw9Var6 = this.b;
        if (cw9Var6 == cw9Var) {
            if (cw9Var6 != cw9Var5 && cw9Var5 != null) {
                cw9Var4 = b(cw9Var6);
            }
            this.b = cw9Var4;
        }
    }

    public final cw9 b(cw9 cw9Var) {
        switch (this.c) {
            case 0:
                return cw9Var.c;
            default:
                return cw9Var.d;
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
        cw9 cw9Var;
        cw9 cw9Var2 = this.b;
        cw9 cw9Var3 = this.a;
        if (cw9Var2 != cw9Var3 && cw9Var3 != null) {
            cw9Var = b(cw9Var2);
        } else {
            cw9Var = null;
        }
        this.b = cw9Var;
        return cw9Var2;
    }
}
