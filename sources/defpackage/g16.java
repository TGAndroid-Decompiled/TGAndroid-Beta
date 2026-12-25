package defpackage;
public final class g16 extends j16 {
    public final byte d;
    public final h16 e;

    public g16(h16 h16Var, byte b) {
        this.d = b;
        this.e = h16Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        h16 h16Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof g68) {
                    g68 g68Var = (g68) obj;
                    if (g68Var.a() > 0) {
                        if (((fq9) h16Var).e.b(g68Var.a) == g68Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((fq9) h16Var).contains(obj);
        }
    }

    @Override
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override
    public final boolean m() {
        switch (this.d) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override
    public final wtc iterator() {
        return c().listIterator(0);
    }

    @Override
    public final x06 r() {
        return new x16(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        h16 h16Var = this.e;
        switch (b) {
            case 0:
                return h16Var.o().size();
            default:
                return ((fq9) h16Var).e.c;
        }
    }
}
