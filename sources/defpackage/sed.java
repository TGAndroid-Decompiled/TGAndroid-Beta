package defpackage;
public final class sed extends cfd {
    public final transient cfd r;

    public sed(cfd cfdVar) {
        super((byte) 3);
        this.r = cfdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        cfd cfdVar = this.r;
        ecf.a(i, cfdVar.size());
        return cfdVar.get((cfdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        cfd cfdVar = this.r;
        int lastIndexOf = cfdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (cfdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        cfd cfdVar = this.r;
        int indexOf = cfdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (cfdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final cfd y() {
        return this.r;
    }

    @Override
    public final cfd subList(int i, int i2) {
        cfd cfdVar = this.r;
        ecf.b(i, i2, cfdVar.size());
        return cfdVar.subList(cfdVar.size() - i2, cfdVar.size() - i).y();
    }
}
