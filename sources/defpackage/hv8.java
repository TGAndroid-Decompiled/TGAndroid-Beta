package defpackage;
public final class hv8 implements Runnable {
    public final byte a;
    public final x0d b;

    public hv8(x0d x0dVar, byte b) {
        this.a = b;
        this.b = x0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x0d x0dVar = this.b;
        switch (b) {
            case 0:
                x0dVar.l0();
                return;
            case 1:
                x0dVar.c0();
                return;
            default:
                x0dVar.onFirstFrameRendered();
                return;
        }
    }
}
