package defpackage;
public final class uw8 implements Runnable {
    public final byte a;
    public final h3d b;

    public uw8(h3d h3dVar, byte b) {
        this.a = b;
        this.b = h3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h3d h3dVar = this.b;
        switch (b) {
            case 0:
                h3dVar.m0();
                return;
            case 1:
                h3dVar.g0();
                return;
            default:
                h3dVar.onFirstFrameRendered();
                return;
        }
    }
}
