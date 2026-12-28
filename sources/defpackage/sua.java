package defpackage;
public final class sua extends pv5 {
    public final transient Object d;

    public sua(Object obj) {
        obj.getClass();
        this.d = obj;
    }

    @Override
    public final dv5 c() {
        return dv5.u(this.d);
    }

    @Override
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override
    public final int g(int i, Object[] objArr) {
        objArr[i] = this.d;
        return i + 1;
    }

    @Override
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final b5f iterator() {
        return new t16(this.d);
    }

    @Override
    public final int size() {
        return 1;
    }

    @Override
    public final String toString() {
        return "[" + this.d.toString() + ']';
    }
}
