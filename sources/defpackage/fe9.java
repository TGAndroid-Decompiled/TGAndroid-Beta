package defpackage;
public final class fe9 extends bs5 {
    public final transient tr5 d;
    public final transient ge9 e;

    public fe9(tr5 tr5Var, ge9 ge9Var) {
        this.d = tr5Var;
        this.e = ge9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final pr5 h() {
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
    public final yec iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
