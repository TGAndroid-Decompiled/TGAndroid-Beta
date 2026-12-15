package defpackage;
public final class ceb implements Runnable {
    public final byte a;
    public final peb b;

    public ceb(peb pebVar, byte b) {
        this.a = b;
        this.b = pebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        peb pebVar = this.b;
        switch (b) {
            case 0:
                pebVar.j1.f();
                return;
            case 1:
                pebVar.j1.f();
                return;
            case 2:
                pebVar.dismiss();
                py6.d0(pebVar.a).i2(pebVar.getContext(), pebVar.I1, 1, pebVar.B1, false, false);
                return;
            case 3:
                lj7.s1(pebVar.a).I3("stickers", pebVar.B1, 1, null);
                return;
            default:
                pebVar.dismiss();
                py6.d0(pebVar.a).i2(pebVar.getContext(), pebVar.I1, 1, pebVar.B1, false, false);
                return;
        }
    }
}
