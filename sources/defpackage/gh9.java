package defpackage;
public final class gh9 extends nu5 {
    public final transient fu5 d;
    public final transient hh9 e;

    public gh9(fu5 fu5Var, hh9 hh9Var) {
        this.d = fu5Var;
        this.e = hh9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final bu5 h() {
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
    public final bic iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
