package defpackage;
public final class n3a implements Runnable {
    public final byte a;
    public final o3a b;

    public n3a(o3a o3aVar, byte b) {
        this.a = b;
        this.b = o3aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o3a o3aVar = this.b;
        switch (b) {
            case 0:
                o3aVar.dismiss();
                return;
            default:
                o3aVar.b();
                return;
        }
    }
}
