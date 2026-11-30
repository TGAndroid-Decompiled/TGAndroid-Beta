package defpackage;
public final class qqd extends drd {
    public final transient drd r;

    public qqd(drd drdVar) {
        super((byte) 4);
        this.r = drdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        drd drdVar = this.r;
        t9f.a(i, drdVar.size());
        return drdVar.get((drdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        drd drdVar = this.r;
        int lastIndexOf = drdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (drdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        drd drdVar = this.r;
        int indexOf = drdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (drdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final drd y() {
        return this.r;
    }

    @Override
    public final drd subList(int i, int i2) {
        drd drdVar = this.r;
        t9f.b(i, i2, drdVar.size());
        return drdVar.subList(drdVar.size() - i2, drdVar.size() - i).y();
    }
}
