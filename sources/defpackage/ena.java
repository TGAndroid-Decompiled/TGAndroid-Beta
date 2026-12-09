package defpackage;
public final class ena implements Runnable {
    public final byte a;
    public final gna b;

    public ena(gna gnaVar, byte b) {
        this.a = b;
        this.b = gnaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gna gnaVar = this.b;
        switch (b) {
            case 0:
                gnaVar.post(new ena(gnaVar, (byte) 1));
                return;
            default:
                gnaVar.c0.N0 = true;
                gnaVar.I.clear();
                gnaVar.J.clear();
                gnaVar.K.clear();
                gnaVar.invalidate();
                return;
        }
    }
}
