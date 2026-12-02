package defpackage;
public final class usd extends htd {
    public final transient htd r;

    public usd(htd htdVar) {
        super((byte) 4);
        this.r = htdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        htd htdVar = this.r;
        ybf.a(i, htdVar.size());
        return htdVar.get((htdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        htd htdVar = this.r;
        int lastIndexOf = htdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (htdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        htd htdVar = this.r;
        int indexOf = htdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (htdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final htd y() {
        return this.r;
    }

    @Override
    public final htd subList(int i, int i2) {
        htd htdVar = this.r;
        ybf.b(i, i2, htdVar.size());
        return htdVar.subList(htdVar.size() - i2, htdVar.size() - i).y();
    }
}
