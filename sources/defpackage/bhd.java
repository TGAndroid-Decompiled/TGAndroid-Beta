package defpackage;
public final class bhd extends lhd {
    public final transient lhd r;

    public bhd(lhd lhdVar) {
        super((byte) 3);
        this.r = lhdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        lhd lhdVar = this.r;
        qef.a(i, lhdVar.size());
        return lhdVar.get((lhdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        lhd lhdVar = this.r;
        int lastIndexOf = lhdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (lhdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        lhd lhdVar = this.r;
        int indexOf = lhdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (lhdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final lhd y() {
        return this.r;
    }

    @Override
    public final lhd subList(int i, int i2) {
        lhd lhdVar = this.r;
        qef.b(i, i2, lhdVar.size());
        return lhdVar.subList(lhdVar.size() - i2, lhdVar.size() - i).y();
    }
}
