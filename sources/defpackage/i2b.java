package defpackage;
public final class i2b implements Runnable {
    public final byte a;
    public final y2b b;

    public i2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                y2bVar.N1 = true;
                y2bVar.F0(null);
                hm.d3(new i2b(y2bVar, (byte) 1), 240L);
                return;
            case 1:
                y2bVar.dismiss();
                return;
            default:
                n2b n2bVar = y2bVar.s1;
                n2bVar.G = false;
                n2bVar.invalidate();
                return;
        }
    }
}
