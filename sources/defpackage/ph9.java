package defpackage;
public final class ph9 extends ou5 {
    public final transient gu5 d;
    public final transient qh9 e;

    public ph9(gu5 gu5Var, qh9 qh9Var) {
        this.d = gu5Var;
        this.e = qh9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final cu5 h() {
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
    public final lic iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
