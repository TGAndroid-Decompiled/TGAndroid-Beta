package defpackage;
public final class lya implements Runnable {
    public final byte a;
    public final p0b b;

    public lya(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.V1();
                return;
            case 1:
                p0bVar.onBackPressed();
                return;
            default:
                new qh5(p0bVar.getContext()).show();
                return;
        }
    }
}
