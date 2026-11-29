package defpackage;
public final class ewb implements Runnable {
    public final byte a;
    public final lwb b;

    public ewb(lwb lwbVar, byte b) {
        this.a = b;
        this.b = lwbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lwb lwbVar = this.b;
        switch (b) {
            case 0:
                lwbVar.b(false);
                return;
            case 1:
                lwbVar.c();
                return;
            default:
                lwbVar.b(false);
                return;
        }
    }
}
