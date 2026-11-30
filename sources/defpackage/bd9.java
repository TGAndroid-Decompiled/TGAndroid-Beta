package defpackage;
public final class bd9 extends er5 {
    public final transient wq5 d;
    public final transient cd9 e;

    public bd9(wq5 wq5Var, cd9 cd9Var) {
        this.d = wq5Var;
        this.e = cd9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final sq5 h() {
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
    public final tdc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
