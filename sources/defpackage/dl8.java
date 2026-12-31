package defpackage;
public final class dl8 implements Runnable {
    public final byte a;
    public final zof b;

    public dl8(zof zofVar, byte b) {
        this.a = b;
        this.b = zofVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zof zofVar = this.b;
        switch (b) {
            case 0:
                zofVar.k1();
                return;
            case 1:
                zofVar.O0();
                return;
            default:
                zofVar.onFirstFrameRendered();
                return;
        }
    }
}
