package defpackage;
public final class ge9 extends as5 {
    public final transient sr5 d;
    public final transient he9 e;

    public ge9(sr5 sr5Var, he9 he9Var) {
        this.d = sr5Var;
        this.e = he9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final or5 h() {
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
    public final afc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
