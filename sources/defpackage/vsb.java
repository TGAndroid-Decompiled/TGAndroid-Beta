package defpackage;
public final class vsb extends zsb {
    public int d;

    @Override
    public final int a(itb itbVar, btb btbVar, usb usbVar, int i, boolean z) {
        return Math.max(0, this.a - usbVar.a(btbVar, i));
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
