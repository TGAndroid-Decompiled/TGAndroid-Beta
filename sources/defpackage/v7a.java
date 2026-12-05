package defpackage;
public final class v7a implements Runnable {
    public final byte a;
    public final w7a b;

    public v7a(w7a w7aVar, byte b) {
        this.a = b;
        this.b = w7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w7a w7aVar = this.b;
        switch (b) {
            case 0:
                w7aVar.dismiss();
                return;
            default:
                w7aVar.b();
                return;
        }
    }
}
