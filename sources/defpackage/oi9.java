package defpackage;
public final class oi9 extends nv5 {
    public final transient fv5 d;
    public final transient pi9 e;

    public oi9(fv5 fv5Var, pi9 pi9Var) {
        this.d = fv5Var;
        this.e = pi9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final bv5 h() {
        return this.e;
    }

    @Override
    public final int i(int i, Object[] objArr) {
        return this.e.i(i, objArr);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final fkc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
