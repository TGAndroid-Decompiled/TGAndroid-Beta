package defpackage;
public final class dp4 implements Runnable {
    public final byte a;
    public final fyb b;

    public dp4(fyb fybVar, byte b) {
        this.a = b;
        this.b = fybVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fyb fybVar = this.b;
        switch (b) {
            case 0:
                uv7.e().k(276, fybVar, Boolean.TRUE, null, -1);
                return;
            default:
                fybVar.r();
                return;
        }
    }
}
