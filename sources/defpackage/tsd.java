package defpackage;
public final class tsd extends gtd {
    public final transient gtd r;

    public tsd(gtd gtdVar) {
        super((byte) 4);
        this.r = gtdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        gtd gtdVar = this.r;
        xbf.a(i, gtdVar.size());
        return gtdVar.get((gtdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        gtd gtdVar = this.r;
        int lastIndexOf = gtdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (gtdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        gtd gtdVar = this.r;
        int indexOf = gtdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (gtdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final gtd y() {
        return this.r;
    }

    @Override
    public final gtd subList(int i, int i2) {
        gtd gtdVar = this.r;
        xbf.b(i, i2, gtdVar.size());
        return gtdVar.subList(gtdVar.size() - i2, gtdVar.size() - i).y();
    }
}
