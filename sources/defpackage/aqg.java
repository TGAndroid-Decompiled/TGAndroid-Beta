package defpackage;
public final class aqg extends dqg {
    public final transient int h;
    public final transient int n;
    public final dqg r;

    public aqg(dqg dqgVar, int i, int i2) {
        super((byte) 1);
        this.r = dqgVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override
    public final Object get(int i) {
        hmi.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override
    public final Object[] k() {
        return this.r.k();
    }

    @Override
    public final dqg subList(int i, int i2) {
        hmi.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
