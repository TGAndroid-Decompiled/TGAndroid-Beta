package defpackage;
public final class kng extends xng {
    public final transient xng r;

    public kng(xng xngVar) {
        super((byte) 4);
        this.r = xngVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        xng xngVar = this.r;
        q7i.a(i, xngVar.size());
        return xngVar.get((xngVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        xng xngVar = this.r;
        int lastIndexOf = xngVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (xngVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        xng xngVar = this.r;
        int indexOf = xngVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (xngVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final xng y() {
        return this.r;
    }

    @Override
    public final xng subList(int i, int i2) {
        xng xngVar = this.r;
        q7i.b(i, i2, xngVar.size());
        return xngVar.subList(xngVar.size() - i2, xngVar.size() - i).y();
    }
}
