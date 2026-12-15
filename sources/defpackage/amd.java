package defpackage;
public final class amd extends kmd {
    public final transient kmd r;

    public amd(kmd kmdVar) {
        super((byte) 3);
        this.r = kmdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        kmd kmdVar = this.r;
        xjf.a(i, kmdVar.size());
        return kmdVar.get((kmdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        kmd kmdVar = this.r;
        int lastIndexOf = kmdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (kmdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        kmd kmdVar = this.r;
        int indexOf = kmdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (kmdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final kmd y() {
        return this.r;
    }

    @Override
    public final kmd subList(int i, int i2) {
        kmd kmdVar = this.r;
        xjf.b(i, i2, kmdVar.size());
        return kmdVar.subList(kmdVar.size() - i2, kmdVar.size() - i).y();
    }
}
