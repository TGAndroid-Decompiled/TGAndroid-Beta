package defpackage;
public final class e8a implements Runnable {
    public final byte a;
    public final uz b;

    public e8a(uz uzVar, byte b) {
        this.a = b;
        this.b = uzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uz uzVar = this.b;
        switch (b) {
            case 0:
                ul.G3(((i7a) uzVar.g2).h);
                return;
            default:
                uzVar.requestFocus();
                return;
        }
    }
}
