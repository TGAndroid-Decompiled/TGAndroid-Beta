package defpackage;
public final class aid extends kid {
    public final transient kid r;

    public aid(kid kidVar) {
        super((byte) 3);
        this.r = kidVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        kid kidVar = this.r;
        qff.a(i, kidVar.size());
        return kidVar.get((kidVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        kid kidVar = this.r;
        int lastIndexOf = kidVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (kidVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        kid kidVar = this.r;
        int indexOf = kidVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (kidVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final kid y() {
        return this.r;
    }

    @Override
    public final kid subList(int i, int i2) {
        kid kidVar = this.r;
        qff.b(i, i2, kidVar.size());
        return kidVar.subList(kidVar.size() - i2, kidVar.size() - i).y();
    }
}
