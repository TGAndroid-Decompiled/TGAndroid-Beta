package defpackage;
public final class jmd extends tmd {
    public final transient tmd r;

    public jmd(tmd tmdVar) {
        super((byte) 3);
        this.r = tmdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        tmd tmdVar = this.r;
        hkf.a(i, tmdVar.size());
        return tmdVar.get((tmdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        tmd tmdVar = this.r;
        int lastIndexOf = tmdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (tmdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        tmd tmdVar = this.r;
        int indexOf = tmdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (tmdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final tmd y() {
        return this.r;
    }

    @Override
    public final tmd subList(int i, int i2) {
        tmd tmdVar = this.r;
        hkf.b(i, i2, tmdVar.size());
        return tmdVar.subList(tmdVar.size() - i2, tmdVar.size() - i).y();
    }
}
