package defpackage;
public final class t5a implements Runnable {
    public final byte a;
    public final u5a b;

    public t5a(u5a u5aVar, byte b) {
        this.a = b;
        this.b = u5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u5a u5aVar = this.b;
        switch (b) {
            case 0:
                u5aVar.dismiss();
                return;
            default:
                u5aVar.b();
                return;
        }
    }
}
