package defpackage;
public final class es5 extends hs5 {
    public final byte d;
    public final fs5 e;

    public es5(fs5 fs5Var, byte b) {
        this.d = b;
        this.e = fs5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        fs5 fs5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof hw7) {
                    hw7 hw7Var = (hw7) obj;
                    if (hw7Var.a() > 0) {
                        if (((ce9) fs5Var).e.b(hw7Var.a) == hw7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ce9) fs5Var).contains(obj);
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
    public final vgf iterator() {
        return c().listIterator(0);
    }

    @Override
    public final vr5 r() {
        return new vs5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        fs5 fs5Var = this.e;
        switch (b) {
            case 0:
                return fs5Var.o().size();
            default:
                return ((ce9) fs5Var).e.c;
        }
    }
}
