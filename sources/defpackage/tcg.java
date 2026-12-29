package defpackage;
public final class tcg extends ddg {
    public final transient ddg r;

    public tcg(ddg ddgVar) {
        super((byte) 3);
        this.r = ddgVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        ddg ddgVar = this.r;
        uci.a(i, ddgVar.size());
        return ddgVar.get((ddgVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        ddg ddgVar = this.r;
        int lastIndexOf = ddgVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (ddgVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        ddg ddgVar = this.r;
        int indexOf = ddgVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (ddgVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final ddg y() {
        return this.r;
    }

    @Override
    public final ddg subList(int i, int i2) {
        ddg ddgVar = this.r;
        uci.b(i, i2, ddgVar.size());
        return ddgVar.subList(ddgVar.size() - i2, ddgVar.size() - i).y();
    }
}
