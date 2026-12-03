package defpackage;
public final class ve9 extends us5 {
    public final transient ms5 d;
    public final transient we9 e;

    public ve9(ms5 ms5Var, we9 we9Var) {
        this.d = ms5Var;
        this.e = we9Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.d.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final is5 h() {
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
    public final ufc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
