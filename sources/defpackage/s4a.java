package defpackage;
public final class s4a implements Runnable {
    public final byte a;
    public final py b;

    public s4a(py pyVar, byte b) {
        this.a = b;
        this.b = pyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        py pyVar = this.b;
        switch (b) {
            case 0:
                hl.F3(((w3a) pyVar.g2).h);
                return;
            default:
                pyVar.requestFocus();
                return;
        }
    }
}
