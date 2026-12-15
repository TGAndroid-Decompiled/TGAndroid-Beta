package defpackage;
public final class dxd extends qxd {
    public final transient qxd r;

    public dxd(qxd qxdVar) {
        super((byte) 4);
        this.r = qxdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        qxd qxdVar = this.r;
        mgf.a(i, qxdVar.size());
        return qxdVar.get((qxdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        qxd qxdVar = this.r;
        int lastIndexOf = qxdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (qxdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        qxd qxdVar = this.r;
        int indexOf = qxdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (qxdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final qxd y() {
        return this.r;
    }

    @Override
    public final qxd subList(int i, int i2) {
        qxd qxdVar = this.r;
        mgf.b(i, i2, qxdVar.size());
        return qxdVar.subList(qxdVar.size() - i2, qxdVar.size() - i).y();
    }
}
