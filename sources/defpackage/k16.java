package defpackage;
public final class k16 extends n16 {
    public final byte d;
    public final l16 e;

    public k16(l16 l16Var, byte b) {
        this.d = b;
        this.e = l16Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        l16 l16Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof u68) {
                    u68 u68Var = (u68) obj;
                    if (u68Var.a() > 0) {
                        if (((fr9) l16Var).e.b(u68Var.a) == u68Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((fr9) l16Var).contains(obj);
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
    public final fvc iterator() {
        return c().listIterator(0);
    }

    @Override
    public final b16 r() {
        return new b26(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        l16 l16Var = this.e;
        switch (b) {
            case 0:
                return l16Var.o().size();
            default:
                return ((fr9) l16Var).e.c;
        }
    }
}
