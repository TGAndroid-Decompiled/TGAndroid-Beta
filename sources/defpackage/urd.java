package defpackage;
public final class urd extends hsd {
    public final transient hsd r;

    public urd(hsd hsdVar) {
        super((byte) 4);
        this.r = hsdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        hsd hsdVar = this.r;
        yaf.a(i, hsdVar.size());
        return hsdVar.get((hsdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        hsd hsdVar = this.r;
        int lastIndexOf = hsdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (hsdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        hsd hsdVar = this.r;
        int indexOf = hsdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (hsdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final hsd y() {
        return this.r;
    }

    @Override
    public final hsd subList(int i, int i2) {
        hsd hsdVar = this.r;
        yaf.b(i, i2, hsdVar.size());
        return hsdVar.subList(hsdVar.size() - i2, hsdVar.size() - i).y();
    }
}
