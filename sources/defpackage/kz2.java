package defpackage;
public abstract class kz2 extends c2 implements fz2 {
    public static final jz2 b = new jz2(dm5.b, new iz2((byte) 0));

    public kz2() {
        super(dm5.b);
    }

    public void d(hz2 hz2Var, Runnable runnable) {
        he3.d.d(hz2Var, runnable);
    }

    public boolean e(hz2 hz2Var) {
        return !(this instanceof r3f);
    }

    public kz2 f(int i) {
        xqh.a(i);
        return new hb6(this, i);
    }

    @Override
    public final fz2 get(gz2 gz2Var) {
        fz2 fz2Var;
        gz2Var.getClass();
        if (gz2Var instanceof jz2) {
            jz2 jz2Var = (jz2) gz2Var;
            gz2 gz2Var2 = this.a;
            if ((gz2Var2 != jz2Var && jz2Var.b != gz2Var2) || (fz2Var = (fz2) jz2Var.a.invoke(this)) == null) {
                return null;
            }
            return fz2Var;
        } else if (dm5.b != gz2Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final hz2 minusKey(gz2 gz2Var) {
        gz2Var.getClass();
        if (gz2Var instanceof jz2) {
            jz2 jz2Var = (jz2) gz2Var;
            gz2 gz2Var2 = this.a;
            if (gz2Var2 != jz2Var && jz2Var.b != gz2Var2) {
                return this;
            }
            if (((fz2) jz2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (dm5.b != gz2Var) {
            return this;
        }
        return z54.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + lb3.a(this);
    }
}
