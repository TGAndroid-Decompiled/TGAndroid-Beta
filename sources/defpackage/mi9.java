package defpackage;
public final class mi9 extends lv5 {
    public final transient dv5 d;
    public final transient ni9 e;

    public mi9(dv5 dv5Var, ni9 ni9Var) {
        this.d = dv5Var;
        this.e = ni9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final zu5 h() {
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
    public final dkc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
