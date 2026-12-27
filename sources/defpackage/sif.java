package defpackage;
public final class sif extends cjf {
    public final transient cjf r;

    public sif(cjf cjfVar) {
        super((byte) 3);
        this.r = cjfVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        cjf cjfVar = this.r;
        iih.a(i, cjfVar.size());
        return cjfVar.get((cjfVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        cjf cjfVar = this.r;
        int lastIndexOf = cjfVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (cjfVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        cjf cjfVar = this.r;
        int indexOf = cjfVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (cjfVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final cjf y() {
        return this.r;
    }

    @Override
    public final cjf subList(int i, int i2) {
        cjf cjfVar = this.r;
        iih.b(i, i2, cjfVar.size());
        return cjfVar.subList(cjfVar.size() - i2, cjfVar.size() - i).y();
    }
}
