package defpackage;
public final class lg9 extends kt5 {
    public final transient ct5 d;
    public final transient mg9 e;

    public lg9(ct5 ct5Var, mg9 mg9Var) {
        this.d = ct5Var;
        this.e = mg9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final ys5 h() {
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
    public final rhc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
