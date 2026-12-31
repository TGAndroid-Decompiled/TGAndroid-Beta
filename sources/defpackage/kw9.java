package defpackage;

import java.util.Iterator;
public final class kw9 extends lw9 implements Iterator {
    public jw9 a;
    public boolean b = true;
    public final mw9 c;

    public kw9(mw9 mw9Var) {
        this.c = mw9Var;
    }

    @Override
    public final void a(jw9 jw9Var) {
        boolean z;
        jw9 jw9Var2 = this.a;
        if (jw9Var == jw9Var2) {
            jw9 jw9Var3 = jw9Var2.d;
            this.a = jw9Var3;
            if (jw9Var3 == null) {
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
        jw9 jw9Var = this.a;
        if (jw9Var != null && jw9Var.c != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        jw9 jw9Var;
        if (this.b) {
            this.b = false;
            jw9 jw9Var2 = this.c.a;
            this.a = jw9Var2;
            return jw9Var2;
        }
        jw9 jw9Var3 = this.a;
        if (jw9Var3 != null) {
            jw9Var = jw9Var3.c;
        } else {
            jw9Var = null;
        }
        this.a = jw9Var;
        return jw9Var;
    }
}
