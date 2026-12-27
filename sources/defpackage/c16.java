package defpackage;
public final class c16 extends f16 {
    public final byte d;
    public final d16 e;

    public c16(d16 d16Var, byte b) {
        this.d = b;
        this.e = d16Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        d16 d16Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof p68) {
                    p68 p68Var = (p68) obj;
                    if (p68Var.a() > 0) {
                        if (((zq9) d16Var).e.b(p68Var.a) == p68Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((zq9) d16Var).contains(obj);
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
    public final jee iterator() {
        return c().listIterator(0);
    }

    @Override
    public final t06 r() {
        return new t16(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        d16 d16Var = this.e;
        switch (b) {
            case 0:
                return d16Var.o().size();
            default:
                return ((zq9) d16Var).e.c;
        }
    }
}
