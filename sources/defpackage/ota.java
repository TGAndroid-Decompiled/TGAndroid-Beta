package defpackage;
public final class ota implements Runnable {
    public final byte a;
    public final kua b;

    public ota(kua kuaVar, byte b) {
        this.a = b;
        this.b = kuaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                kuaVar.setVisibility(8);
                return;
            default:
                kuaVar.setVisibility(8);
                return;
        }
    }
}
