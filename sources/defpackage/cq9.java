package defpackage;
public final class cq9 extends j16 {
    public final transient b16 d;
    public final transient dq9 e;

    public cq9(b16 b16Var, dq9 dq9Var) {
        this.d = b16Var;
        this.e = dq9Var;
    }

    @Override
    public final x06 c() {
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
    public final wtc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
