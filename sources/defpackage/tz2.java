package defpackage;
public abstract class tz2 extends d2 implements oz2 {
    public static final sz2 b = new sz2(pl2.b, new rz2((byte) 0));

    public tz2() {
        super(pl2.b);
    }

    public void c(qz2 qz2Var, Runnable runnable) {
        yd3.d.c(qz2Var, runnable);
    }

    public boolean d(qz2 qz2Var) {
        return !(this instanceof ugc);
    }

    public tz2 e(int i) {
        m1f.a(i);
        return new ea6(this, i);
    }

    @Override
    public final oz2 get(pz2 pz2Var) {
        oz2 oz2Var;
        pz2Var.getClass();
        if (pz2Var instanceof sz2) {
            sz2 sz2Var = (sz2) pz2Var;
            pz2 pz2Var2 = this.a;
            if ((pz2Var2 != sz2Var && sz2Var.b != pz2Var2) || (oz2Var = (oz2) sz2Var.a.invoke(this)) == null) {
                return null;
            }
            return oz2Var;
        } else if (pl2.b != pz2Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final qz2 minusKey(pz2 pz2Var) {
        pz2Var.getClass();
        if (pz2Var instanceof sz2) {
            sz2 sz2Var = (sz2) pz2Var;
            pz2 pz2Var2 = this.a;
            if (pz2Var2 != sz2Var && sz2Var.b != pz2Var2) {
                return this;
            }
            if (((oz2) sz2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (pl2.b != pz2Var) {
            return this;
        }
        return e54.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + sb3.a(this);
    }
}
