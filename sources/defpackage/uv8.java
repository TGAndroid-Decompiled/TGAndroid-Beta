package defpackage;
public final class uv8 implements Runnable {
    public final byte a;
    public final w1d b;

    public uv8(w1d w1dVar, byte b) {
        this.a = b;
        this.b = w1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w1d w1dVar = this.b;
        switch (b) {
            case 0:
                w1dVar.l0();
                return;
            case 1:
                w1dVar.h0();
                return;
            default:
                w1dVar.onFirstFrameRendered();
                return;
        }
    }
}
