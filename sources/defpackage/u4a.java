package defpackage;
public final class u4a implements Runnable {
    public final byte a;
    public final v4a b;

    public u4a(v4a v4aVar, byte b) {
        this.a = b;
        this.b = v4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v4a v4aVar = this.b;
        switch (b) {
            case 0:
                v4aVar.dismiss();
                return;
            default:
                v4aVar.b();
                return;
        }
    }
}
