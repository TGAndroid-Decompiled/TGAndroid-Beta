package defpackage;
public final class iv5 extends lv5 {
    public final byte d;
    public final jv5 e;

    public iv5(jv5 jv5Var, byte b) {
        this.d = b;
        this.e = jv5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        jv5 jv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof cz7) {
                    cz7 cz7Var = (cz7) obj;
                    if (cz7Var.a() > 0) {
                        if (((pi9) jv5Var).e.b(cz7Var.a) == cz7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((pi9) jv5Var).contains(obj);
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
    public final dkc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final zu5 r() {
        return new xv5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        jv5 jv5Var = this.e;
        switch (b) {
            case 0:
                pi9 pi9Var = (pi9) jv5Var;
                iv5 iv5Var = pi9Var.h;
                if (iv5Var == null) {
                    iv5Var = new iv5(pi9Var, (byte) 1);
                    pi9Var.h = iv5Var;
                }
                return iv5Var.size();
            default:
                return ((pi9) jv5Var).e.c;
        }
    }
}
