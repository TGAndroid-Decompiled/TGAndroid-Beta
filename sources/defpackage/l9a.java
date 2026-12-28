package defpackage;
public final class l9a implements Runnable {
    public final byte a;
    public final m9a b;

    public l9a(m9a m9aVar, byte b) {
        this.a = b;
        this.b = m9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m9a m9aVar = this.b;
        switch (b) {
            case 0:
                m9aVar.dismiss();
                return;
            default:
                m9aVar.b();
                return;
        }
    }
}
