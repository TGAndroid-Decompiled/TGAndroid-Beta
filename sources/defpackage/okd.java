package defpackage;
public final class okd extends ykd {
    public final transient ykd r;

    public okd(ykd ykdVar) {
        super((byte) 3);
        this.r = ykdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        ykd ykdVar = this.r;
        kif.a(i, ykdVar.size());
        return ykdVar.get((ykdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        ykd ykdVar = this.r;
        int lastIndexOf = ykdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (ykdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        ykd ykdVar = this.r;
        int indexOf = ykdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (ykdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final ykd y() {
        return this.r;
    }

    @Override
    public final ykd subList(int i, int i2) {
        ykd ykdVar = this.r;
        kif.b(i, i2, ykdVar.size());
        return ykdVar.subList(ykdVar.size() - i2, ykdVar.size() - i).y();
    }
}
