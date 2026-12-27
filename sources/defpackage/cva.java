package defpackage;
public final class cva implements Runnable {
    public final byte a;
    public final dva b;

    public cva(dva dvaVar, byte b) {
        this.a = b;
        this.b = dvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dva dvaVar = this.b;
        switch (b) {
            case 0:
                if (dvaVar.x) {
                    dvaVar.d();
                    return;
                }
                return;
            default:
                dvaVar.invalidateSelf();
                return;
        }
    }
}
