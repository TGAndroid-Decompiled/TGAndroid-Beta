package defpackage;
public final class ub9 extends aq5 {
    public final transient sp5 d;
    public final transient vb9 e;

    public ub9(sp5 sp5Var, vb9 vb9Var) {
        this.d = sp5Var;
        this.e = vb9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final op5 h() {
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
    public final mcc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
