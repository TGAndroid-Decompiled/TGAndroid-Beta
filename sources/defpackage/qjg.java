package defpackage;
public final class qjg extends dkg {
    public final transient dkg r;

    public qjg(dkg dkgVar) {
        super((byte) 4);
        this.r = dkgVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        dkg dkgVar = this.r;
        y3i.a(i, dkgVar.size());
        return dkgVar.get((dkgVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        dkg dkgVar = this.r;
        int lastIndexOf = dkgVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (dkgVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        dkg dkgVar = this.r;
        int indexOf = dkgVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (dkgVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final dkg y() {
        return this.r;
    }

    @Override
    public final dkg subList(int i, int i2) {
        dkg dkgVar = this.r;
        y3i.b(i, i2, dkgVar.size());
        return dkgVar.subList(dkgVar.size() - i2, dkgVar.size() - i).y();
    }
}
