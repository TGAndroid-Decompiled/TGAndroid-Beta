package defpackage;
public final class baa implements Runnable {
    public final byte a;
    public final caa b;

    public baa(caa caaVar, byte b) {
        this.a = b;
        this.b = caaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        caa caaVar = this.b;
        switch (b) {
            case 0:
                caaVar.dismiss();
                return;
            default:
                caaVar.b();
                return;
        }
    }
}
