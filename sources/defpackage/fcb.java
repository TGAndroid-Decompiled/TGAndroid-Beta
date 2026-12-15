package defpackage;
public final class fcb implements Runnable {
    public final byte a;
    public final gcb b;

    public fcb(gcb gcbVar, byte b) {
        this.a = b;
        this.b = gcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gcb gcbVar = this.b;
        switch (b) {
            case 0:
                gcbVar.b();
                return;
            default:
                gcbVar.b();
                return;
        }
    }
}
