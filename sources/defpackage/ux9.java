package defpackage;

import java.util.Iterator;
public final class ux9 extends xx9 implements Iterator {
    public vx9 a;
    public vx9 b;
    public final byte c;

    public ux9(vx9 vx9Var, vx9 vx9Var2, byte b) {
        this.c = b;
        this.a = vx9Var2;
        this.b = vx9Var;
    }

    @Override
    public final void a(vx9 vx9Var) {
        vx9 vx9Var2;
        vx9 vx9Var3 = this.a;
        vx9 vx9Var4 = null;
        if (vx9Var3 == vx9Var && vx9Var == this.b) {
            this.b = null;
            this.a = null;
            vx9Var3 = null;
        }
        vx9 vx9Var5 = vx9Var3;
        if (vx9Var3 == vx9Var) {
            switch (this.c) {
                case 0:
                    vx9Var2 = vx9Var3.d;
                    break;
                default:
                    vx9Var2 = vx9Var3.c;
                    break;
            }
            vx9Var5 = vx9Var2;
            this.a = vx9Var5;
        }
        vx9 vx9Var6 = this.b;
        if (vx9Var6 == vx9Var) {
            if (vx9Var6 != vx9Var5 && vx9Var5 != null) {
                vx9Var4 = b(vx9Var6);
            }
            this.b = vx9Var4;
        }
    }

    public final vx9 b(vx9 vx9Var) {
        switch (this.c) {
            case 0:
                return vx9Var.c;
            default:
                return vx9Var.d;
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
        vx9 vx9Var;
        vx9 vx9Var2 = this.b;
        vx9 vx9Var3 = this.a;
        if (vx9Var2 != vx9Var3 && vx9Var3 != null) {
            vx9Var = b(vx9Var2);
        } else {
            vx9Var = null;
        }
        this.b = vx9Var;
        return vx9Var2;
    }
}
