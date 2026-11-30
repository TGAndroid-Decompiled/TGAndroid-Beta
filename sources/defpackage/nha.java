package defpackage;
public final class nha implements Runnable {
    public final byte a;
    public final pha b;

    public nha(pha phaVar, byte b) {
        this.a = b;
        this.b = phaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pha phaVar = this.b;
        switch (b) {
            case 0:
                phaVar.post(new nha(phaVar, (byte) 1));
                return;
            default:
                phaVar.c0.N0 = true;
                phaVar.I.clear();
                phaVar.J.clear();
                phaVar.K.clear();
                phaVar.invalidate();
                return;
        }
    }
}
