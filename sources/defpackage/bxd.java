package defpackage;
public final class bxd extends oxd {
    public final transient oxd r;

    public bxd(oxd oxdVar) {
        super((byte) 4);
        this.r = oxdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        oxd oxdVar = this.r;
        kgf.a(i, oxdVar.size());
        return oxdVar.get((oxdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        oxd oxdVar = this.r;
        int lastIndexOf = oxdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (oxdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        oxd oxdVar = this.r;
        int indexOf = oxdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (oxdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final oxd y() {
        return this.r;
    }

    @Override
    public final oxd subList(int i, int i2) {
        oxd oxdVar = this.r;
        kgf.b(i, i2, oxdVar.size());
        return oxdVar.subList(oxdVar.size() - i2, oxdVar.size() - i).y();
    }
}
