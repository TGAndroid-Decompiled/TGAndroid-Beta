package defpackage;
public final class mv5 extends pv5 {
    public final byte d;
    public final nv5 e;

    public mv5(nv5 nv5Var, byte b) {
        this.d = b;
        this.e = nv5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        nv5 nv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof iz7) {
                    iz7 iz7Var = (iz7) obj;
                    if (iz7Var.a() > 0) {
                        if (((uh9) nv5Var).e.b(iz7Var.a) == iz7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((uh9) nv5Var).contains(obj);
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
    public final b5f iterator() {
        return c().listIterator(0);
    }

    @Override
    public final dv5 r() {
        return new dw5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        nv5 nv5Var = this.e;
        switch (b) {
            case 0:
                return nv5Var.o().size();
            default:
                return ((uh9) nv5Var).e.c;
        }
    }
}
