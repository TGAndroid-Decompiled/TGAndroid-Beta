package defpackage;
public final class gkd extends qkd {
    public final transient qkd r;

    public gkd(qkd qkdVar) {
        super((byte) 3);
        this.r = qkdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        qkd qkdVar = this.r;
        cif.a(i, qkdVar.size());
        return qkdVar.get((qkdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        qkd qkdVar = this.r;
        int lastIndexOf = qkdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (qkdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        qkd qkdVar = this.r;
        int indexOf = qkdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (qkdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final qkd y() {
        return this.r;
    }

    @Override
    public final qkd subList(int i, int i2) {
        qkd qkdVar = this.r;
        cif.b(i, i2, qkdVar.size());
        return qkdVar.subList(qkdVar.size() - i2, qkdVar.size() - i).y();
    }
}
