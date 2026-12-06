package defpackage;
public final class ht5 extends kt5 {
    public final byte d;
    public final it5 e;

    public ht5(it5 it5Var, byte b) {
        this.d = b;
        this.e = it5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        it5 it5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof jx7) {
                    jx7 jx7Var = (jx7) obj;
                    if (jx7Var.a() > 0) {
                        if (((og9) it5Var).e.b(jx7Var.a) == jx7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((og9) it5Var).contains(obj);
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
    public final rhc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final ys5 r() {
        return new wt5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        it5 it5Var = this.e;
        switch (b) {
            case 0:
                og9 og9Var = (og9) it5Var;
                ht5 ht5Var = og9Var.h;
                if (ht5Var == null) {
                    ht5Var = new ht5(og9Var, (byte) 1);
                    og9Var.h = ht5Var;
                }
                return ht5Var.size();
            default:
                return ((og9) it5Var).e.c;
        }
    }
}
