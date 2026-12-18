package defpackage;
public final class kp9 extends g06 {
    public final transient yz5 d;
    public final transient lp9 e;

    public kp9(yz5 yz5Var, lp9 lp9Var) {
        this.d = yz5Var;
        this.e = lp9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final uz5 f() {
        return this.e;
    }

    @Override
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final xsc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
