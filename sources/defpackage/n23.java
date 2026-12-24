package defpackage;
public abstract class n23 extends c2 implements i23 {
    public static final m23 b = new m23(bs5.a, new l23((byte) 0));

    public n23() {
        super(bs5.a);
    }

    public void d(k23 k23Var, Runnable runnable) {
        kh3.d.d(k23Var, runnable);
    }

    public boolean e(k23 k23Var) {
        return !(this instanceof vtc);
    }

    public n23 f(int i) {
        ahf.a(i);
        return new sh6(this, i);
    }

    @Override
    public final i23 get(j23 j23Var) {
        i23 i23Var;
        j23Var.getClass();
        if (j23Var instanceof m23) {
            m23 m23Var = (m23) j23Var;
            j23 j23Var2 = this.a;
            if ((j23Var2 != m23Var && m23Var.b != j23Var2) || (i23Var = (i23) m23Var.a.invoke(this)) == null) {
                return null;
            }
            return i23Var;
        } else if (bs5.a != j23Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final k23 minusKey(j23 j23Var) {
        j23Var.getClass();
        if (j23Var instanceof m23) {
            m23 m23Var = (m23) j23Var;
            j23 j23Var2 = this.a;
            if (j23Var2 != m23Var && m23Var.b != j23Var2) {
                return this;
            }
            if (((i23) m23Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (bs5.a != j23Var) {
            return this;
        }
        return v94.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + qe3.a(this);
    }
}
