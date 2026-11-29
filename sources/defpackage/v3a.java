package defpackage;
public final class v3a implements Runnable {
    public final byte a;
    public final w3a b;

    public v3a(w3a w3aVar, byte b) {
        this.a = b;
        this.b = w3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w3a w3aVar = this.b;
        switch (b) {
            case 0:
                w3aVar.dismiss();
                return;
            default:
                w3aVar.b();
                return;
        }
    }
}
