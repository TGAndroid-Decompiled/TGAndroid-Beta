package defpackage;
public final class r1c extends v1c {
    public int d;

    @Override
    public final int a(e2c e2cVar, x1c x1cVar, q1c q1cVar, int i, boolean z) {
        return Math.max(0, this.a - q1cVar.a(x1cVar, i));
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
