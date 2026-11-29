package defpackage;
public final class uha implements Runnable {
    public final byte a;
    public final wha b;

    public uha(wha whaVar, byte b) {
        this.a = b;
        this.b = whaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wha whaVar = this.b;
        switch (b) {
            case 0:
                whaVar.post(new uha(whaVar, (byte) 1));
                return;
            default:
                whaVar.c0.N0 = true;
                whaVar.I.clear();
                whaVar.J.clear();
                whaVar.K.clear();
                whaVar.invalidate();
                return;
        }
    }
}
