package defpackage;

import java.util.Iterator;
public final class tu9 extends wu9 implements Iterator {
    public uu9 a;
    public uu9 b;
    public final byte c;

    public tu9(uu9 uu9Var, uu9 uu9Var2, byte b) {
        this.c = b;
        this.a = uu9Var2;
        this.b = uu9Var;
    }

    @Override
    public final void a(uu9 uu9Var) {
        uu9 uu9Var2;
        uu9 uu9Var3 = this.a;
        uu9 uu9Var4 = null;
        if (uu9Var3 == uu9Var && uu9Var == this.b) {
            this.b = null;
            this.a = null;
            uu9Var3 = null;
        }
        uu9 uu9Var5 = uu9Var3;
        if (uu9Var3 == uu9Var) {
            switch (this.c) {
                case 0:
                    uu9Var2 = uu9Var3.d;
                    break;
                default:
                    uu9Var2 = uu9Var3.c;
                    break;
            }
            uu9Var5 = uu9Var2;
            this.a = uu9Var5;
        }
        uu9 uu9Var6 = this.b;
        if (uu9Var6 == uu9Var) {
            if (uu9Var6 != uu9Var5 && uu9Var5 != null) {
                uu9Var4 = b(uu9Var6);
            }
            this.b = uu9Var4;
        }
    }

    public final uu9 b(uu9 uu9Var) {
        switch (this.c) {
            case 0:
                return uu9Var.c;
            default:
                return uu9Var.d;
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
        uu9 uu9Var;
        uu9 uu9Var2 = this.b;
        uu9 uu9Var3 = this.a;
        if (uu9Var2 != uu9Var3 && uu9Var3 != null) {
            uu9Var = b(uu9Var2);
        } else {
            uu9Var = null;
        }
        this.b = uu9Var;
        return uu9Var2;
    }
}
