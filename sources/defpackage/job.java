package defpackage;
public final class job extends nob {
    public int d;

    @Override
    public final int a(wob wobVar, pob pobVar, iob iobVar, int i, boolean z) {
        return Math.max(0, this.a - iobVar.a(pobVar, i));
    }

    @Override
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override
    public final void c() {
        super.c();
        this.d = Integer.MIN_VALUE;
    }

    @Override
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
