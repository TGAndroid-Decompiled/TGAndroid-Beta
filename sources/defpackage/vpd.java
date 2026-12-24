package defpackage;
public final class vpd extends fqd {
    public final transient fqd r;

    public vpd(fqd fqdVar) {
        super((byte) 3);
        this.r = fqdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        fqd fqdVar = this.r;
        onf.a(i, fqdVar.size());
        return fqdVar.get((fqdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        fqd fqdVar = this.r;
        int lastIndexOf = fqdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (fqdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        fqd fqdVar = this.r;
        int indexOf = fqdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (fqdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final fqd y() {
        return this.r;
    }

    @Override
    public final fqd subList(int i, int i2) {
        fqd fqdVar = this.r;
        onf.b(i, i2, fqdVar.size());
        return fqdVar.subList(fqdVar.size() - i2, fqdVar.size() - i).y();
    }
}
