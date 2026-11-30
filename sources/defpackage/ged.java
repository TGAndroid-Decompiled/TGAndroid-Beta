package defpackage;
public final class ged extends qed {
    public final transient qed r;

    public ged(qed qedVar) {
        super((byte) 3);
        this.r = qedVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        qed qedVar = this.r;
        sbf.a(i, qedVar.size());
        return qedVar.get((qedVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        qed qedVar = this.r;
        int lastIndexOf = qedVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (qedVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        qed qedVar = this.r;
        int indexOf = qedVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (qedVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final qed y() {
        return this.r;
    }

    @Override
    public final qed subList(int i, int i2) {
        qed qedVar = this.r;
        sbf.b(i, i2, qedVar.size());
        return qedVar.subList(qedVar.size() - i2, qedVar.size() - i).y();
    }
}
