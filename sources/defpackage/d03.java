package defpackage;
public abstract class d03 extends d2 implements yz2 {
    public static final c03 b = new c03(bm2.b, new b03((byte) 0));

    public d03() {
        super(bm2.b);
    }

    public void d(a03 a03Var, Runnable runnable) {
        he3.d.d(a03Var, runnable);
    }

    public boolean e(a03 a03Var) {
        return !(this instanceof mlc);
    }

    public d03 f(int i) {
        a7f.a(i);
        return new rb6(this, i);
    }

    @Override
    public final yz2 get(zz2 zz2Var) {
        yz2 yz2Var;
        zz2Var.getClass();
        if (zz2Var instanceof c03) {
            c03 c03Var = (c03) zz2Var;
            zz2 zz2Var2 = this.a;
            if ((zz2Var2 != c03Var && c03Var.b != zz2Var2) || (yz2Var = (yz2) c03Var.a.invoke(this)) == null) {
                return null;
            }
            return yz2Var;
        } else if (bm2.b != zz2Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final a03 minusKey(zz2 zz2Var) {
        zz2Var.getClass();
        if (zz2Var instanceof c03) {
            c03 c03Var = (c03) zz2Var;
            zz2 zz2Var2 = this.a;
            if (zz2Var2 != c03Var && c03Var.b != zz2Var2) {
                return this;
            }
            if (((yz2) c03Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (bm2.b != zz2Var) {
            return this;
        }
        return t54.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + bc3.a(this);
    }
}
