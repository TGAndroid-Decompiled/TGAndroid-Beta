package defpackage;
public final class aaa implements Runnable {
    public final byte a;
    public final baa b;

    public aaa(baa baaVar, byte b) {
        this.a = b;
        this.b = baaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        baa baaVar = this.b;
        switch (b) {
            case 0:
                baaVar.dismiss();
                return;
            default:
                baaVar.b();
                return;
        }
    }
}
