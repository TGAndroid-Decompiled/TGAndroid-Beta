package defpackage;
public final class ku5 extends nu5 {
    public final byte d;
    public final lu5 e;

    public ku5(lu5 lu5Var, byte b) {
        this.d = b;
        this.e = lu5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        lu5 lu5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof by7) {
                    by7 by7Var = (by7) obj;
                    if (by7Var.a() > 0) {
                        if (((jh9) lu5Var).e.b(by7Var.a) == by7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((jh9) lu5Var).contains(obj);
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
    public final bic iterator() {
        return h().listIterator(0);
    }

    @Override
    public final bu5 r() {
        return new zu5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        lu5 lu5Var = this.e;
        switch (b) {
            case 0:
                jh9 jh9Var = (jh9) lu5Var;
                ku5 ku5Var = jh9Var.h;
                if (ku5Var == null) {
                    ku5Var = new ku5(jh9Var, (byte) 1);
                    jh9Var.h = ku5Var;
                }
                return ku5Var.size();
            default:
                return ((jh9) lu5Var).e.c;
        }
    }
}
