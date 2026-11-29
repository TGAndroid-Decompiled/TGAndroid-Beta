package defpackage;
public final class kpd extends xpd {
    public final transient xpd r;

    public kpd(xpd xpdVar) {
        super((byte) 4);
        this.r = xpdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        xpd xpdVar = this.r;
        m8f.a(i, xpdVar.size());
        return xpdVar.get((xpdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        xpd xpdVar = this.r;
        int lastIndexOf = xpdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (xpdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        xpd xpdVar = this.r;
        int indexOf = xpdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (xpdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final xpd y() {
        return this.r;
    }

    @Override
    public final xpd subList(int i, int i2) {
        xpd xpdVar = this.r;
        m8f.b(i, i2, xpdVar.size());
        return xpdVar.subList(xpdVar.size() - i2, xpdVar.size() - i).y();
    }
}
