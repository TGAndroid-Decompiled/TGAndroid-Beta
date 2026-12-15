package defpackage;
public final class h9b implements Runnable {
    public final byte a;
    public final x9b b;

    public h9b(x9b x9bVar, byte b) {
        this.a = b;
        this.b = x9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x9b x9bVar = this.b;
        switch (b) {
            case 0:
                x9bVar.J1 = true;
                x9bVar.z0(null);
                bm.g3(new h9b(x9bVar, (byte) 1), 240L);
                return;
            case 1:
                x9bVar.dismiss();
                return;
            default:
                m9b m9bVar = x9bVar.o1;
                m9bVar.G = false;
                m9bVar.invalidate();
                return;
        }
    }
}
