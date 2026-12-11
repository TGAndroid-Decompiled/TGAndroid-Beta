package defpackage;

import java.util.Iterator;
public final class a0a extends b0a implements Iterator {
    public zz9 a;
    public boolean b = true;
    public final c0a c;

    public a0a(c0a c0aVar) {
        this.c = c0aVar;
    }

    @Override
    public final void a(zz9 zz9Var) {
        boolean z;
        zz9 zz9Var2 = this.a;
        if (zz9Var == zz9Var2) {
            zz9 zz9Var3 = zz9Var2.d;
            this.a = zz9Var3;
            if (zz9Var3 == null) {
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
        zz9 zz9Var = this.a;
        if (zz9Var != null && zz9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        zz9 zz9Var;
        if (this.b) {
            this.b = false;
            zz9 zz9Var2 = this.c.a;
            this.a = zz9Var2;
            return zz9Var2;
        }
        zz9 zz9Var3 = this.a;
        if (zz9Var3 != null) {
            zz9Var = zz9Var3.c;
        } else {
            zz9Var = null;
        }
        this.a = zz9Var;
        return zz9Var;
    }
}
