package defpackage;
public final class u6b implements Runnable {
    public final byte a;
    public final k7b b;

    public u6b(k7b k7bVar, byte b) {
        this.a = b;
        this.b = k7bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k7b k7bVar = this.b;
        switch (b) {
            case 0:
                k7bVar.J1 = true;
                k7bVar.z0(null);
                pl.f3(new u6b(k7bVar, (byte) 1), 240L);
                return;
            case 1:
                k7bVar.dismiss();
                return;
            default:
                z6b z6bVar = k7bVar.o1;
                z6bVar.G = false;
                z6bVar.invalidate();
                return;
        }
    }
}
