package defpackage;
public final class vjd extends fkd {
    public final transient fkd r;

    public vjd(fkd fkdVar) {
        super((byte) 3);
        this.r = fkdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        fkd fkdVar = this.r;
        phf.a(i, fkdVar.size());
        return fkdVar.get((fkdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        fkd fkdVar = this.r;
        int lastIndexOf = fkdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (fkdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        fkd fkdVar = this.r;
        int indexOf = fkdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (fkdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final fkd y() {
        return this.r;
    }

    @Override
    public final fkd subList(int i, int i2) {
        fkd fkdVar = this.r;
        phf.b(i, i2, fkdVar.size());
        return fkdVar.subList(fkdVar.size() - i2, fkdVar.size() - i).y();
    }
}
