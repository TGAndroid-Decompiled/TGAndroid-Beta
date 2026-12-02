package defpackage;
public final class bid extends lid {
    public final transient lid r;

    public bid(lid lidVar) {
        super((byte) 3);
        this.r = lidVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        lid lidVar = this.r;
        rff.a(i, lidVar.size());
        return lidVar.get((lidVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        lid lidVar = this.r;
        int lastIndexOf = lidVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (lidVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        lid lidVar = this.r;
        int indexOf = lidVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (lidVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final lid y() {
        return this.r;
    }

    @Override
    public final lid subList(int i, int i2) {
        lid lidVar = this.r;
        rff.b(i, i2, lidVar.size());
        return lidVar.subList(lidVar.size() - i2, lidVar.size() - i).y();
    }
}
