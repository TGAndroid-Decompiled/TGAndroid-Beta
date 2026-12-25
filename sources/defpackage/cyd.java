package defpackage;
public final class cyd extends myd {
    public final transient myd r;

    public cyd(myd mydVar) {
        super((byte) 3);
        this.r = mydVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        myd mydVar = this.r;
        oxf.a(i, mydVar.size());
        return mydVar.get((mydVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        myd mydVar = this.r;
        int lastIndexOf = mydVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (mydVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        myd mydVar = this.r;
        int indexOf = mydVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (mydVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final myd y() {
        return this.r;
    }

    @Override
    public final myd subList(int i, int i2) {
        myd mydVar = this.r;
        oxf.b(i, i2, mydVar.size());
        return mydVar.subList(mydVar.size() - i2, mydVar.size() - i).y();
    }
}
