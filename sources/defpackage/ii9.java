package defpackage;
public final class ii9 extends iv5 {
    public final transient av5 d;
    public final transient ji9 e;

    public ii9(av5 av5Var, ji9 ji9Var) {
        this.d = av5Var;
        this.e = ji9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final wu5 h() {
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
    public final ujc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
