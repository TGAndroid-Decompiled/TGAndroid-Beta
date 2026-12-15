package defpackage;
public final class daa implements Runnable {
    public final byte a;
    public final eaa b;

    public daa(eaa eaaVar, byte b) {
        this.a = b;
        this.b = eaaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.dismiss();
                return;
            default:
                eaaVar.b();
                return;
        }
    }
}
