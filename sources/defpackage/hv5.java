package defpackage;
public final class hv5 extends kv5 {
    public final byte d;
    public final iv5 e;

    public hv5(iv5 iv5Var, byte b) {
        this.d = b;
        this.e = iv5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        iv5 iv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof bz7) {
                    bz7 bz7Var = (bz7) obj;
                    if (bz7Var.a() > 0) {
                        if (((oi9) iv5Var).e.b(bz7Var.a) == bz7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((oi9) iv5Var).contains(obj);
        }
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
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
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
    public final bkc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final yu5 r() {
        return new wv5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        iv5 iv5Var = this.e;
        switch (b) {
            case 0:
                oi9 oi9Var = (oi9) iv5Var;
                hv5 hv5Var = oi9Var.h;
                if (hv5Var == null) {
                    hv5Var = new hv5(oi9Var, (byte) 1);
                    oi9Var.h = hv5Var;
                }
                return hv5Var.size();
            default:
                return ((oi9) iv5Var).e.c;
        }
    }
}
