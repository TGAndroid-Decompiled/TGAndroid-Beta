package defpackage;
public final class fxd extends sxd {
    public final transient sxd r;

    public fxd(sxd sxdVar) {
        super((byte) 4);
        this.r = sxdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        sxd sxdVar = this.r;
        ogf.a(i, sxdVar.size());
        return sxdVar.get((sxdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        sxd sxdVar = this.r;
        int lastIndexOf = sxdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (sxdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        sxd sxdVar = this.r;
        int indexOf = sxdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (sxdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final sxd y() {
        return this.r;
    }

    @Override
    public final sxd subList(int i, int i2) {
        sxd sxdVar = this.r;
        ogf.b(i, i2, sxdVar.size());
        return sxdVar.subList(sxdVar.size() - i2, sxdVar.size() - i).y();
    }
}
