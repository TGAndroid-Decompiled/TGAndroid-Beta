package defpackage;
public final class ikg extends skg {
    public final transient skg r;

    public ikg(skg skgVar) {
        super((byte) 3);
        this.r = skgVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        skg skgVar = this.r;
        ami.a(i, skgVar.size());
        return skgVar.get((skgVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        skg skgVar = this.r;
        int lastIndexOf = skgVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (skgVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        skg skgVar = this.r;
        int indexOf = skgVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (skgVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final skg y() {
        return this.r;
    }

    @Override
    public final skg subList(int i, int i2) {
        skg skgVar = this.r;
        ami.b(i, i2, skgVar.size());
        return skgVar.subList(skgVar.size() - i2, skgVar.size() - i).y();
    }
}
