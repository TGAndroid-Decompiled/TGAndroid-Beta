package defpackage;
public final class rwd extends exd {
    public final transient exd r;

    public rwd(exd exdVar) {
        super((byte) 4);
        this.r = exdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        exd exdVar = this.r;
        agf.a(i, exdVar.size());
        return exdVar.get((exdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        exd exdVar = this.r;
        int lastIndexOf = exdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (exdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        exd exdVar = this.r;
        int indexOf = exdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (exdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final exd y() {
        return this.r;
    }

    @Override
    public final exd subList(int i, int i2) {
        exd exdVar = this.r;
        agf.b(i, i2, exdVar.size());
        return exdVar.subList(exdVar.size() - i2, exdVar.size() - i).y();
    }
}
