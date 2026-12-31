package defpackage;
public final class g5a implements Runnable {
    public final byte a;
    public final h5a b;

    public g5a(h5a h5aVar, byte b) {
        this.a = b;
        this.b = h5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h5a h5aVar = this.b;
        switch (b) {
            case 0:
                h5aVar.dismiss();
                return;
            default:
                h5aVar.b();
                return;
        }
    }
}
