package defpackage;
public final class t8a implements Runnable {
    public final byte a;
    public final u8a b;

    public t8a(u8a u8aVar, byte b) {
        this.a = b;
        this.b = u8aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u8a u8aVar = this.b;
        switch (b) {
            case 0:
                u8aVar.dismiss();
                return;
            default:
                u8aVar.b();
                return;
        }
    }
}
