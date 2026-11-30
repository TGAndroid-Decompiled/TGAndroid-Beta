package defpackage;
public final class epd extends lpd {
    public final transient int r;
    public final transient int s;
    public final lpd w;

    public epd(lpd lpdVar, int i, int i2) {
        super((byte) 4);
        this.w = lpdVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        a8f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override
    public final int q() {
        return this.w.s() + this.r + this.s;
    }

    @Override
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override
    public final int size() {
        return this.s;
    }

    @Override
    public final Object[] v() {
        return this.w.v();
    }

    @Override
    public final lpd subList(int i, int i2) {
        a8f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
