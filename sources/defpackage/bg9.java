package defpackage;
public final class bg9 extends dt5 {
    public final transient vs5 d;
    public final transient cg9 e;

    public bg9(vs5 vs5Var, cg9 cg9Var) {
        this.d = vs5Var;
        this.e = cg9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final rs5 h() {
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
    public final khc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
