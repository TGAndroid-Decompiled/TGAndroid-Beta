package defpackage;
public final class ehg extends khg {
    public final transient int c;
    public final transient int d;
    public final khg e;

    public ehg(khg khgVar, int i, int i2) {
        this.e = khgVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override
    public final Object get(int i) {
        t3i.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final Object[] m() {
        return this.e.m();
    }

    @Override
    public final khg subList(int i, int i2) {
        t3i.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.d;
    }
}
