package defpackage;
public final class m6a implements Runnable {
    public final byte a;
    public final n6a b;

    public m6a(n6a n6aVar, byte b) {
        this.a = b;
        this.b = n6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 0:
                n6aVar.dismiss();
                return;
            default:
                n6aVar.b();
                return;
        }
    }
}
