package defpackage;
public final class i3b implements Runnable {
    public final byte a;
    public final y3b b;

    public i3b(y3b y3bVar, byte b) {
        this.a = b;
        this.b = y3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y3b y3bVar = this.b;
        switch (b) {
            case 0:
                y3bVar.N1 = true;
                y3bVar.F0(null);
                hl.e3(new i3b(y3bVar, (byte) 1), 240L);
                return;
            case 1:
                y3bVar.dismiss();
                return;
            default:
                n3b n3bVar = y3bVar.s1;
                n3bVar.G = false;
                n3bVar.invalidate();
                return;
        }
    }
}
