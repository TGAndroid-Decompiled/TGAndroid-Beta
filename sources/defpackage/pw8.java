package defpackage;
public final class pw8 implements Runnable {
    public final byte a;
    public final nme b;

    public pw8(nme nmeVar, byte b) {
        this.a = b;
        this.b = nmeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nme nmeVar = this.b;
        switch (b) {
            case 0:
                nmeVar.u0();
                return;
            case 1:
                nmeVar.l0();
                return;
            default:
                nmeVar.onFirstFrameRendered();
                return;
        }
    }
}
