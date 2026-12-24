package defpackage;
public final class bae extends oae {
    public final transient oae r;

    public bae(oae oaeVar) {
        super((byte) 4);
        this.r = oaeVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        oae oaeVar = this.r;
        vtf.a(i, oaeVar.size());
        return oaeVar.get((oaeVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        oae oaeVar = this.r;
        int lastIndexOf = oaeVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (oaeVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        oae oaeVar = this.r;
        int indexOf = oaeVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (oaeVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final oae y() {
        return this.r;
    }

    @Override
    public final oae subList(int i, int i2) {
        oae oaeVar = this.r;
        vtf.b(i, i2, oaeVar.size());
        return oaeVar.subList(oaeVar.size() - i2, oaeVar.size() - i).y();
    }
}
