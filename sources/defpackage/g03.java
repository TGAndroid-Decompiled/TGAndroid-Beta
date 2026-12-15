package defpackage;
public abstract class g03 extends d2 implements b03 {
    public static final f03 b = new f03(bm2.b, new e03((byte) 0));

    public g03() {
        super(bm2.b);
    }

    public void c(d03 d03Var, Runnable runnable) {
        me3.d.c(d03Var, runnable);
    }

    public boolean d(d03 d03Var) {
        return !(this instanceof nic);
    }

    public g03 e(int i) {
        i3f.a(i);
        return new ab6(this, i);
    }

    @Override
    public final b03 get(c03 c03Var) {
        b03 b03Var;
        c03Var.getClass();
        if (c03Var instanceof f03) {
            f03 f03Var = (f03) c03Var;
            c03 c03Var2 = this.a;
            if ((c03Var2 != f03Var && f03Var.b != c03Var2) || (b03Var = (b03) f03Var.a.invoke(this)) == null) {
                return null;
            }
            return b03Var;
        } else if (bm2.b != c03Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        c03Var.getClass();
        if (c03Var instanceof f03) {
            f03 f03Var = (f03) c03Var;
            c03 c03Var2 = this.a;
            if (c03Var2 != f03Var && f03Var.b != c03Var2) {
                return this;
            }
            if (((b03) f03Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (bm2.b != c03Var) {
            return this;
        }
        return s54.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + gc3.a(this);
    }
}
