package defpackage;
public final class uta implements Runnable {
    public final byte a;
    public final vta b;

    public uta(vta vtaVar, byte b) {
        this.a = b;
        this.b = vtaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vta vtaVar = this.b;
        switch (b) {
            case 0:
                if (vtaVar.x) {
                    vtaVar.d();
                    return;
                }
                return;
            default:
                vtaVar.invalidateSelf();
                return;
        }
    }
}
