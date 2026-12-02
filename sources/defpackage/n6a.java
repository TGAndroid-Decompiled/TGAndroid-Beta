package defpackage;
public final class n6a implements Runnable {
    public final byte a;
    public final o6a b;

    public n6a(o6a o6aVar, byte b) {
        this.a = b;
        this.b = o6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o6a o6aVar = this.b;
        switch (b) {
            case 0:
                o6aVar.dismiss();
                return;
            default:
                o6aVar.b();
                return;
        }
    }
}
