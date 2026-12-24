package defpackage;
public final class cr9 extends n16 {
    public final transient f16 d;
    public final transient dr9 e;

    public cr9(f16 f16Var, dr9 dr9Var) {
        this.d = f16Var;
        this.e = dr9Var;
    }

    @Override
    public final b16 c() {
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
    public final fvc iterator() {
        return this.e.listIterator(0);
    }

    @Override
    public final int size() {
        return this.d.size();
    }
}
