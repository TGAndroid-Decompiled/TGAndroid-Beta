package defpackage;
public final class s0b implements Runnable {
    public final byte a;
    public final c3b b;
    public final gfd c;

    public s0b(c3b c3bVar, gfd gfdVar, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = gfdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gfd gfdVar = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                gj7.w1(c3bVar.a).f4(gfdVar.updates, false);
                return;
            default:
                gj7.w1(c3bVar.a).f4(gfdVar.updates, false);
                return;
        }
    }
}
