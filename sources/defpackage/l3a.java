package defpackage;
public final class l3a implements Runnable {
    public final byte a;
    public final py b;

    public l3a(py pyVar, byte b) {
        this.a = b;
        this.b = pyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        py pyVar = this.b;
        switch (b) {
            case 0:
                gl.F3(((p2a) pyVar.g2).h);
                return;
            default:
                pyVar.requestFocus();
                return;
        }
    }
}
