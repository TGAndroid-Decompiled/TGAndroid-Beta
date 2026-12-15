package defpackage;
public final class nmd extends xmd {
    public final transient xmd r;

    public nmd(xmd xmdVar) {
        super((byte) 3);
        this.r = xmdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        xmd xmdVar = this.r;
        lkf.a(i, xmdVar.size());
        return xmdVar.get((xmdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        xmd xmdVar = this.r;
        int lastIndexOf = xmdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (xmdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        xmd xmdVar = this.r;
        int indexOf = xmdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (xmdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final xmd y() {
        return this.r;
    }

    @Override
    public final xmd subList(int i, int i2) {
        xmd xmdVar = this.r;
        lkf.b(i, i2, xmdVar.size());
        return xmdVar.subList(xmdVar.size() - i2, xmdVar.size() - i).y();
    }
}
