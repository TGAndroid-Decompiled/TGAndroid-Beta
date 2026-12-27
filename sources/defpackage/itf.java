package defpackage;
public final class itf extends vtf {
    public final transient vtf r;

    public itf(vtf vtfVar) {
        super((byte) 4);
        this.r = vtfVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        vtf vtfVar = this.r;
        gdh.a(i, vtfVar.size());
        return vtfVar.get((vtfVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        vtf vtfVar = this.r;
        int lastIndexOf = vtfVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (vtfVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        vtf vtfVar = this.r;
        int indexOf = vtfVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (vtfVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final vtf y() {
        return this.r;
    }

    @Override
    public final vtf subList(int i, int i2) {
        vtf vtfVar = this.r;
        gdh.b(i, i2, vtfVar.size());
        return vtfVar.subList(vtfVar.size() - i2, vtfVar.size() - i).y();
    }
}
