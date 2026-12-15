package defpackage;
public final class icb implements Runnable {
    public final byte a;
    public final jcb b;

    public icb(jcb jcbVar, byte b) {
        this.a = b;
        this.b = jcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jcb jcbVar = this.b;
        switch (b) {
            case 0:
                jcbVar.b();
                return;
            default:
                jcbVar.b();
                return;
        }
    }
}
