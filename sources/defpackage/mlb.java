package defpackage;
public final class mlb extends qlb {
    public int d;

    @Override
    public final int a(zlb zlbVar, slb slbVar, llb llbVar, int i, boolean z) {
        return Math.max(0, this.a - llbVar.a(slbVar, i));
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
