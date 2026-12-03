package defpackage;
public final class ts5 extends ws5 {
    public final byte d;
    public final us5 e;

    public ts5(us5 us5Var, byte b) {
        this.d = b;
        this.e = us5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        us5 us5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof tv7) {
                    tv7 tv7Var = (tv7) obj;
                    if (tv7Var.a() > 0) {
                        if (((ze9) us5Var).e.b(tv7Var.a) == tv7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ze9) us5Var).contains(obj);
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
    public final vfc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final ks5 r() {
        return new it5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        us5 us5Var = this.e;
        switch (b) {
            case 0:
                ze9 ze9Var = (ze9) us5Var;
                ts5 ts5Var = ze9Var.h;
                if (ts5Var == null) {
                    ts5Var = new ts5(ze9Var, (byte) 1);
                    ze9Var.h = ts5Var;
                }
                return ts5Var.size();
            default:
                return ((ze9) us5Var).e.c;
        }
    }
}
