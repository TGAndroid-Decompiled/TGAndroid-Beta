package defpackage;

import java.util.Iterator;
public final class dv9 extends gv9 implements Iterator {
    public ev9 a;
    public ev9 b;
    public final byte c;

    public dv9(ev9 ev9Var, ev9 ev9Var2, byte b) {
        this.c = b;
        this.a = ev9Var2;
        this.b = ev9Var;
    }

    @Override
    public final void a(ev9 ev9Var) {
        ev9 ev9Var2;
        ev9 ev9Var3 = this.a;
        ev9 ev9Var4 = null;
        if (ev9Var3 == ev9Var && ev9Var == this.b) {
            this.b = null;
            this.a = null;
            ev9Var3 = null;
        }
        ev9 ev9Var5 = ev9Var3;
        if (ev9Var3 == ev9Var) {
            switch (this.c) {
                case 0:
                    ev9Var2 = ev9Var3.d;
                    break;
                default:
                    ev9Var2 = ev9Var3.c;
                    break;
            }
            ev9Var5 = ev9Var2;
            this.a = ev9Var5;
        }
        ev9 ev9Var6 = this.b;
        if (ev9Var6 == ev9Var) {
            if (ev9Var6 != ev9Var5 && ev9Var5 != null) {
                ev9Var4 = b(ev9Var6);
            }
            this.b = ev9Var4;
        }
    }

    public final ev9 b(ev9 ev9Var) {
        switch (this.c) {
            case 0:
                return ev9Var.c;
            default:
                return ev9Var.d;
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
        ev9 ev9Var;
        ev9 ev9Var2 = this.b;
        ev9 ev9Var3 = this.a;
        if (ev9Var2 != ev9Var3 && ev9Var3 != null) {
            ev9Var = b(ev9Var2);
        } else {
            ev9Var = null;
        }
        this.b = ev9Var;
        return ev9Var2;
    }
}
