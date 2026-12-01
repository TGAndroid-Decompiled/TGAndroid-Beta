package defpackage;
public final class gqd extends vmd {
    public final transient Object[] h;
    public final transient boolean n;
    public final transient boolean r;

    public gqd(int i, Object[] objArr) {
        super((byte) 1);
        this.h = objArr;
        this.n = i;
        this.r = true;
    }

    @Override
    public final Object get(int i) {
        wef.a(i, this.r ? 1 : 0);
        Object obj = this.h[(i << 1) + (this.n ? 1 : 0)];
        obj.getClass();
        return obj;
    }

    @Override
    public final int size() {
        return this.r ? 1 : 0;
    }
}
