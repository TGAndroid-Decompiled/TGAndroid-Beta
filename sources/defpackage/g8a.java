package defpackage;
public final class g8a implements Runnable {
    public final byte a;
    public final h8a b;

    public g8a(h8a h8aVar, byte b) {
        this.a = b;
        this.b = h8aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h8a h8aVar = this.b;
        switch (b) {
            case 0:
                h8aVar.dismiss();
                return;
            default:
                h8aVar.b();
                return;
        }
    }
}
