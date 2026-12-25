package defpackage;
public final class s8e extends f9e {
    public final transient f9e r;

    public s8e(f9e f9eVar) {
        super((byte) 4);
        this.r = f9eVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        f9e f9eVar = this.r;
        nsf.a(i, f9eVar.size());
        return f9eVar.get((f9eVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        f9e f9eVar = this.r;
        int lastIndexOf = f9eVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (f9eVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        f9e f9eVar = this.r;
        int indexOf = f9eVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (f9eVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final f9e y() {
        return this.r;
    }

    @Override
    public final f9e subList(int i, int i2) {
        f9e f9eVar = this.r;
        nsf.b(i, i2, f9eVar.size());
        return f9eVar.subList(f9eVar.size() - i2, f9eVar.size() - i).y();
    }
}
