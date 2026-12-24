package defpackage;
public final class q0e extends d1e {
    public final transient d1e r;

    public q0e(d1e d1eVar) {
        super((byte) 4);
        this.r = d1eVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        d1e d1eVar = this.r;
        ujf.a(i, d1eVar.size());
        return d1eVar.get((d1eVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        d1e d1eVar = this.r;
        int lastIndexOf = d1eVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (d1eVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        d1e d1eVar = this.r;
        int indexOf = d1eVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (d1eVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final d1e y() {
        return this.r;
    }

    @Override
    public final d1e subList(int i, int i2) {
        d1e d1eVar = this.r;
        ujf.b(i, i2, d1eVar.size());
        return d1eVar.subList(d1eVar.size() - i2, d1eVar.size() - i).y();
    }
}
