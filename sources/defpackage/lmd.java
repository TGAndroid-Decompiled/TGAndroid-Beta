package defpackage;
public final class lmd extends vmd {
    public final transient vmd r;

    public lmd(vmd vmdVar) {
        super((byte) 3);
        this.r = vmdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        vmd vmdVar = this.r;
        jkf.a(i, vmdVar.size());
        return vmdVar.get((vmdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        vmd vmdVar = this.r;
        int lastIndexOf = vmdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (vmdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        vmd vmdVar = this.r;
        int indexOf = vmdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (vmdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final vmd y() {
        return this.r;
    }

    @Override
    public final vmd subList(int i, int i2) {
        vmd vmdVar = this.r;
        jkf.b(i, i2, vmdVar.size());
        return vmdVar.subList(vmdVar.size() - i2, vmdVar.size() - i).y();
    }
}
