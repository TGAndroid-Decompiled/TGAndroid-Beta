package defpackage;

import java.util.Iterator;
public final class iw9 extends lw9 implements Iterator {
    public jw9 a;
    public jw9 b;
    public final byte c;

    public iw9(jw9 jw9Var, jw9 jw9Var2, byte b) {
        this.c = b;
        this.a = jw9Var2;
        this.b = jw9Var;
    }

    @Override
    public final void a(jw9 jw9Var) {
        jw9 jw9Var2;
        jw9 jw9Var3 = this.a;
        jw9 jw9Var4 = null;
        if (jw9Var3 == jw9Var && jw9Var == this.b) {
            this.b = null;
            this.a = null;
            jw9Var3 = null;
        }
        jw9 jw9Var5 = jw9Var3;
        if (jw9Var3 == jw9Var) {
            switch (this.c) {
                case 0:
                    jw9Var2 = jw9Var3.d;
                    break;
                default:
                    jw9Var2 = jw9Var3.c;
                    break;
            }
            jw9Var5 = jw9Var2;
            this.a = jw9Var5;
        }
        jw9 jw9Var6 = this.b;
        if (jw9Var6 == jw9Var) {
            if (jw9Var6 != jw9Var5 && jw9Var5 != null) {
                jw9Var4 = b(jw9Var6);
            }
            this.b = jw9Var4;
        }
    }

    public final jw9 b(jw9 jw9Var) {
        switch (this.c) {
            case 0:
                return jw9Var.c;
            default:
                return jw9Var.d;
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
        jw9 jw9Var;
        jw9 jw9Var2 = this.b;
        jw9 jw9Var3 = this.a;
        if (jw9Var2 != jw9Var3 && jw9Var3 != null) {
            jw9Var = b(jw9Var2);
        } else {
            jw9Var = null;
        }
        this.b = jw9Var;
        return jw9Var2;
    }
}
