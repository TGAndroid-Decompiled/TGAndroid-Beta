package defpackage;

import java.util.Iterator;
public final class ex9 extends hx9 implements Iterator {
    public fx9 a;
    public fx9 b;
    public final byte c;

    public ex9(fx9 fx9Var, fx9 fx9Var2, byte b) {
        this.c = b;
        this.a = fx9Var2;
        this.b = fx9Var;
    }

    @Override
    public final void a(fx9 fx9Var) {
        fx9 fx9Var2;
        fx9 fx9Var3 = this.a;
        fx9 fx9Var4 = null;
        if (fx9Var3 == fx9Var && fx9Var == this.b) {
            this.b = null;
            this.a = null;
            fx9Var3 = null;
        }
        fx9 fx9Var5 = fx9Var3;
        if (fx9Var3 == fx9Var) {
            switch (this.c) {
                case 0:
                    fx9Var2 = fx9Var3.d;
                    break;
                default:
                    fx9Var2 = fx9Var3.c;
                    break;
            }
            fx9Var5 = fx9Var2;
            this.a = fx9Var5;
        }
        fx9 fx9Var6 = this.b;
        if (fx9Var6 == fx9Var) {
            if (fx9Var6 != fx9Var5 && fx9Var5 != null) {
                fx9Var4 = b(fx9Var6);
            }
            this.b = fx9Var4;
        }
    }

    public final fx9 b(fx9 fx9Var) {
        switch (this.c) {
            case 0:
                return fx9Var.c;
            default:
                return fx9Var.d;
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
        fx9 fx9Var;
        fx9 fx9Var2 = this.b;
        fx9 fx9Var3 = this.a;
        if (fx9Var2 != fx9Var3 && fx9Var3 != null) {
            fx9Var = b(fx9Var2);
        } else {
            fx9Var = null;
        }
        this.b = fx9Var;
        return fx9Var2;
    }
}
