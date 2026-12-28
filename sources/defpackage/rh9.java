package defpackage;
public final class rh9 extends pv5 {
    public final transient hv5 d;
    public final transient sh9 e;

    public rh9(hv5 hv5Var, sh9 sh9Var) {
        this.d = hv5Var;
        this.e = sh9Var;
    }

    @Override
    public final dv5 c() {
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
    public final int g(int i, Object[] objArr) {
        return this.e.g(i, objArr);
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final b5f iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
