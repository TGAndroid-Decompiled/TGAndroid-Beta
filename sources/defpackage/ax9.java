package defpackage;

import java.util.Iterator;
public final class ax9 extends dx9 implements Iterator {
    public bx9 a;
    public bx9 b;
    public final byte c;

    public ax9(bx9 bx9Var, bx9 bx9Var2, byte b) {
        this.c = b;
        this.a = bx9Var2;
        this.b = bx9Var;
    }

    @Override
    public final void a(bx9 bx9Var) {
        bx9 bx9Var2;
        bx9 bx9Var3 = this.a;
        bx9 bx9Var4 = null;
        if (bx9Var3 == bx9Var && bx9Var == this.b) {
            this.b = null;
            this.a = null;
            bx9Var3 = null;
        }
        bx9 bx9Var5 = bx9Var3;
        if (bx9Var3 == bx9Var) {
            switch (this.c) {
                case 0:
                    bx9Var2 = bx9Var3.d;
                    break;
                default:
                    bx9Var2 = bx9Var3.c;
                    break;
            }
            bx9Var5 = bx9Var2;
            this.a = bx9Var5;
        }
        bx9 bx9Var6 = this.b;
        if (bx9Var6 == bx9Var) {
            if (bx9Var6 != bx9Var5 && bx9Var5 != null) {
                bx9Var4 = b(bx9Var6);
            }
            this.b = bx9Var4;
        }
    }

    public final bx9 b(bx9 bx9Var) {
        switch (this.c) {
            case 0:
                return bx9Var.c;
            default:
                return bx9Var.d;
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
        bx9 bx9Var;
        bx9 bx9Var2 = this.b;
        bx9 bx9Var3 = this.a;
        if (bx9Var2 != bx9Var3 && bx9Var3 != null) {
            bx9Var = b(bx9Var2);
        } else {
            bx9Var = null;
        }
        this.b = bx9Var;
        return bx9Var2;
    }
}
