package defpackage;
public final class lzd extends vzd {
    public final transient vzd r;

    public lzd(vzd vzdVar) {
        super((byte) 3);
        this.r = vzdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        vzd vzdVar = this.r;
        wyf.a(i, vzdVar.size());
        return vzdVar.get((vzdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        vzd vzdVar = this.r;
        int lastIndexOf = vzdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (vzdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        vzd vzdVar = this.r;
        int indexOf = vzdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (vzdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final vzd y() {
        return this.r;
    }

    @Override
    public final vzd subList(int i, int i2) {
        vzd vzdVar = this.r;
        wyf.b(i, i2, vzdVar.size());
        return vzdVar.subList(vzdVar.size() - i2, vzdVar.size() - i).y();
    }
}
