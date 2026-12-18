package defpackage;
public final class m7e extends z7e {
    public final transient z7e r;

    public m7e(z7e z7eVar) {
        super((byte) 4);
        this.r = z7eVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        z7e z7eVar = this.r;
        irf.a(i, z7eVar.size());
        return z7eVar.get((z7eVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        z7e z7eVar = this.r;
        int lastIndexOf = z7eVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (z7eVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        z7e z7eVar = this.r;
        int indexOf = z7eVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (z7eVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final z7e y() {
        return this.r;
    }

    @Override
    public final z7e subList(int i, int i2) {
        z7e z7eVar = this.r;
        irf.b(i, i2, z7eVar.size());
        return z7eVar.subList(z7eVar.size() - i2, z7eVar.size() - i).y();
    }
}
