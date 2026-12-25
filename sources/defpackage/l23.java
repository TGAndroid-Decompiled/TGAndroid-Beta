package defpackage;
public abstract class l23 extends c2 implements g23 {
    public static final k23 b = new k23(xr5.a, new j23((byte) 0));

    public l23() {
        super(xr5.a);
    }

    public void d(i23 i23Var, Runnable runnable) {
        ih3.d.d(i23Var, runnable);
    }

    public boolean e(i23 i23Var) {
        return !(this instanceof msc);
    }

    public l23 f(int i) {
        sff.a(i);
        return new qh6(this, i);
    }

    @Override
    public final g23 get(h23 h23Var) {
        g23 g23Var;
        h23Var.getClass();
        if (h23Var instanceof k23) {
            k23 k23Var = (k23) h23Var;
            h23 h23Var2 = this.a;
            if ((h23Var2 != k23Var && k23Var.b != h23Var2) || (g23Var = (g23) k23Var.a.invoke(this)) == null) {
                return null;
            }
            return g23Var;
        } else if (xr5.a != h23Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final i23 minusKey(h23 h23Var) {
        h23Var.getClass();
        if (h23Var instanceof k23) {
            k23 k23Var = (k23) h23Var;
            h23 h23Var2 = this.a;
            if (h23Var2 != k23Var && k23Var.b != h23Var2) {
                return this;
            }
            if (((g23) k23Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (xr5.a != h23Var) {
            return this;
        }
        return t94.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + oe3.a(this);
    }
}
