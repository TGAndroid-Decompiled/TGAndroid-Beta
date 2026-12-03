package defpackage;
public final class rs5 extends us5 {
    public final byte d;
    public final ss5 e;

    public rs5(ss5 ss5Var, byte b) {
        this.d = b;
        this.e = ss5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        ss5 ss5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof sv7) {
                    sv7 sv7Var = (sv7) obj;
                    if (sv7Var.a() > 0) {
                        if (((ye9) ss5Var).e.b(sv7Var.a) == sv7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ye9) ss5Var).contains(obj);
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
    public final ufc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final is5 r() {
        return new gt5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        ss5 ss5Var = this.e;
        switch (b) {
            case 0:
                ye9 ye9Var = (ye9) ss5Var;
                rs5 rs5Var = ye9Var.h;
                if (rs5Var == null) {
                    rs5Var = new rs5(ye9Var, (byte) 1);
                    ye9Var.h = rs5Var;
                }
                return rs5Var.size();
            default:
                return ((ye9) ss5Var).e.c;
        }
    }
}
