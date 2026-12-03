package defpackage;
public final class g5b implements Runnable {
    public final byte a;
    public final w5b b;

    public g5b(w5b w5bVar, byte b) {
        this.a = b;
        this.b = w5bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w5b w5bVar = this.b;
        switch (b) {
            case 0:
                w5bVar.J1 = true;
                w5bVar.z0(null);
                pl.f3(new g5b(w5bVar, (byte) 1), 240L);
                return;
            case 1:
                w5bVar.dismiss();
                return;
            default:
                l5b l5bVar = w5bVar.o1;
                l5bVar.G = false;
                l5bVar.invalidate();
                return;
        }
    }
}
