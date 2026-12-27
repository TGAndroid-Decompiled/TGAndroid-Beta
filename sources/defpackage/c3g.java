package defpackage;
public final class c3g extends j3g {
    public final transient int c;
    public final transient int d;
    public final j3g e;

    public c3g(j3g j3gVar, int i, int i2) {
        this.e = j3gVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final int g() {
        return this.e.h() + this.c + this.d;
    }

    @Override
    public final Object get(int i) {
        zdh.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override
    public final int h() {
        return this.e.h() + this.c;
    }

    @Override
    public final Object[] l() {
        return this.e.l();
    }

    @Override
    public final j3g subList(int i, int i2) {
        zdh.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.d;
    }
}
