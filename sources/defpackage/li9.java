package defpackage;
public final class li9 extends kv5 {
    public final transient cv5 d;
    public final transient mi9 e;

    public li9(cv5 cv5Var, mi9 mi9Var) {
        this.d = cv5Var;
        this.e = mi9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final yu5 h() {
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
    public final bkc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
