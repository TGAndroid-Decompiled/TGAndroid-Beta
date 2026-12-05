package defpackage;
public final class pjd extends zjd {
    public final transient zjd r;

    public pjd(zjd zjdVar) {
        super((byte) 3);
        this.r = zjdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        zjd zjdVar = this.r;
        jhf.a(i, zjdVar.size());
        return zjdVar.get((zjdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        zjd zjdVar = this.r;
        int lastIndexOf = zjdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (zjdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        zjd zjdVar = this.r;
        int indexOf = zjdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (zjdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final zjd y() {
        return this.r;
    }

    @Override
    public final zjd subList(int i, int i2) {
        zjd zjdVar = this.r;
        jhf.b(i, i2, zjdVar.size());
        return zjdVar.subList(zjdVar.size() - i2, zjdVar.size() - i).y();
    }
}
