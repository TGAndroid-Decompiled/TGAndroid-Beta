package defpackage;
public final class trd extends gsd {
    public final transient gsd r;

    public trd(gsd gsdVar) {
        super((byte) 4);
        this.r = gsdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        gsd gsdVar = this.r;
        xaf.a(i, gsdVar.size());
        return gsdVar.get((gsdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        gsd gsdVar = this.r;
        int lastIndexOf = gsdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (gsdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        gsd gsdVar = this.r;
        int indexOf = gsdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (gsdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final gsd y() {
        return this.r;
    }

    @Override
    public final gsd subList(int i, int i2) {
        gsd gsdVar = this.r;
        xaf.b(i, i2, gsdVar.size());
        return gsdVar.subList(gsdVar.size() - i2, gsdVar.size() - i).y();
    }
}
