package defpackage;
public final class ss5 extends vs5 {
    public final byte d;
    public final ts5 e;

    public ss5(ts5 ts5Var, byte b) {
        this.d = b;
        this.e = ts5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        ts5 ts5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof tv7) {
                    tv7 tv7Var = (tv7) obj;
                    if (tv7Var.a() > 0) {
                        if (((ze9) ts5Var).e.b(tv7Var.a) == tv7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ze9) ts5Var).contains(obj);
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
    public final js5 r() {
        return new ht5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        ts5 ts5Var = this.e;
        switch (b) {
            case 0:
                ze9 ze9Var = (ze9) ts5Var;
                ss5 ss5Var = ze9Var.h;
                if (ss5Var == null) {
                    ss5Var = new ss5(ze9Var, (byte) 1);
                    ze9Var.h = ss5Var;
                }
                return ss5Var.size();
            default:
                return ((ze9) ts5Var).e.c;
        }
    }
}
