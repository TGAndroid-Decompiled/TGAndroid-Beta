package defpackage;
public final class ec9 extends wq5 {
    public final transient oq5 d;
    public final transient fc9 e;

    public ec9(oq5 oq5Var, fc9 fc9Var) {
        this.d = oq5Var;
        this.e = fc9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final kq5 h() {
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
    public final xcc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
