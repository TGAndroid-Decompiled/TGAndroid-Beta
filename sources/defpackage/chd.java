package defpackage;
public final class chd extends mhd {
    public final transient mhd r;

    public chd(mhd mhdVar) {
        super((byte) 3);
        this.r = mhdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        mhd mhdVar = this.r;
        ref.a(i, mhdVar.size());
        return mhdVar.get((mhdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        mhd mhdVar = this.r;
        int lastIndexOf = mhdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (mhdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        mhd mhdVar = this.r;
        int indexOf = mhdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (mhdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final mhd y() {
        return this.r;
    }

    @Override
    public final mhd subList(int i, int i2) {
        mhd mhdVar = this.r;
        ref.b(i, i2, mhdVar.size());
        return mhdVar.subList(mhdVar.size() - i2, mhdVar.size() - i).y();
    }
}
