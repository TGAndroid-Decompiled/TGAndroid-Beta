package defpackage;
public final class ula implements Runnable {
    public final byte a;
    public final vla b;

    public ula(vla vlaVar, byte b) {
        this.a = b;
        this.b = vlaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vla vlaVar = this.b;
        switch (b) {
            case 0:
                if (vlaVar.x) {
                    vlaVar.d();
                    return;
                }
                return;
            default:
                vlaVar.invalidateSelf();
                return;
        }
    }
}
