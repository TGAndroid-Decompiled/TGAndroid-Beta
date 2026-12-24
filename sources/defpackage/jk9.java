package defpackage;
public final class jk9 extends xv5 {
    public final transient pv5 d;
    public final transient kk9 e;

    public jk9(pv5 pv5Var, kk9 kk9Var) {
        this.d = pv5Var;
        this.e = kk9Var;
    }

    @Override
    public final lv5 c() {
        return this.e;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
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
    public final xmc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
