package defpackage;
public final class qrd extends dsd {
    public final transient dsd r;

    public qrd(dsd dsdVar) {
        super((byte) 4);
        this.r = dsdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        dsd dsdVar = this.r;
        uaf.a(i, dsdVar.size());
        return dsdVar.get((dsdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        dsd dsdVar = this.r;
        int lastIndexOf = dsdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (dsdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        dsd dsdVar = this.r;
        int indexOf = dsdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (dsdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final dsd y() {
        return this.r;
    }

    @Override
    public final dsd subList(int i, int i2) {
        dsd dsdVar = this.r;
        uaf.b(i, i2, dsdVar.size());
        return dsdVar.subList(dsdVar.size() - i2, dsdVar.size() - i).y();
    }
}
