package defpackage;
public final class kha implements Runnable {
    public final byte a;
    public final lha b;

    public kha(lha lhaVar, byte b) {
        this.a = b;
        this.b = lhaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lha lhaVar = this.b;
        switch (b) {
            case 0:
                if (lhaVar.x) {
                    lhaVar.d();
                    return;
                }
                return;
            default:
                lhaVar.invalidateSelf();
                return;
        }
    }
}
