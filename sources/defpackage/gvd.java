package defpackage;
public final class gvd extends tvd {
    public final transient tvd r;

    public gvd(tvd tvdVar) {
        super((byte) 4);
        this.r = tvdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        tvd tvdVar = this.r;
        pef.a(i, tvdVar.size());
        return tvdVar.get((tvdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        tvd tvdVar = this.r;
        int lastIndexOf = tvdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (tvdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        tvd tvdVar = this.r;
        int indexOf = tvdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (tvdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final tvd y() {
        return this.r;
    }

    @Override
    public final tvd subList(int i, int i2) {
        tvd tvdVar = this.r;
        pef.b(i, i2, tvdVar.size());
        return tvdVar.subList(tvdVar.size() - i2, tvdVar.size() - i).y();
    }
}
