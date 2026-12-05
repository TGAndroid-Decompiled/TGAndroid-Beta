package defpackage;
public final class jud extends wud {
    public final transient wud r;

    public jud(wud wudVar) {
        super((byte) 4);
        this.r = wudVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        wud wudVar = this.r;
        pdf.a(i, wudVar.size());
        return wudVar.get((wudVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        wud wudVar = this.r;
        int lastIndexOf = wudVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (wudVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        wud wudVar = this.r;
        int indexOf = wudVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (wudVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final wud y() {
        return this.r;
    }

    @Override
    public final wud subList(int i, int i2) {
        wud wudVar = this.r;
        pdf.b(i, i2, wudVar.size());
        return wudVar.subList(wudVar.size() - i2, wudVar.size() - i).y();
    }
}
