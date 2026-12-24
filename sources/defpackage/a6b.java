package defpackage;
public final class a6b extends n16 {
    public final transient Object d;

    public a6b(Object obj) {
        obj.getClass();
        this.d = obj;
    }

    @Override
    public final b16 c() {
        return b16.u(this.d);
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
    public final fvc iterator() {
        return new t76(this.d);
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
