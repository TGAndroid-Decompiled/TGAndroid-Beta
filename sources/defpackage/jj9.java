package defpackage;
public final class jj9 extends rv5 {
    public final transient jv5 d;
    public final transient kj9 e;

    public jj9(jv5 jv5Var, kj9 kj9Var) {
        this.d = jv5Var;
        this.e = kj9Var;
    }

    @Override
    public final fv5 c() {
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
    public final s8f iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
