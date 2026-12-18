package defpackage;
public abstract class l13 extends c2 implements g13 {
    public static final k13 b = new k13(uq5.a, new j13((byte) 0));

    public l13() {
        super(uq5.a);
    }

    public void c(i13 i13Var, Runnable runnable) {
        gg3.d.c(i13Var, runnable);
    }

    public boolean d(i13 i13Var) {
        return !(this instanceof nrc);
    }

    public l13 e(int i) {
        nef.a(i);
        return new jg6(this, i);
    }

    @Override
    public final g13 get(h13 h13Var) {
        g13 g13Var;
        h13Var.getClass();
        if (h13Var instanceof k13) {
            k13 k13Var = (k13) h13Var;
            h13 h13Var2 = this.a;
            if ((h13Var2 != k13Var && k13Var.b != h13Var2) || (g13Var = (g13) k13Var.a.invoke(this)) == null) {
                return null;
            }
            return g13Var;
        } else if (uq5.a != h13Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final i13 minusKey(h13 h13Var) {
        h13Var.getClass();
        if (h13Var instanceof k13) {
            k13 k13Var = (k13) h13Var;
            h13 h13Var2 = this.a;
            if (h13Var2 != k13Var && k13Var.b != h13Var2) {
                return this;
            }
            if (((g13) k13Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (uq5.a != h13Var) {
            return this;
        }
        return o84.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + md3.a(this);
    }
}
