package defpackage;
public final class gcb implements Runnable {
    public final byte a;
    public final hcb b;

    public gcb(hcb hcbVar, byte b) {
        this.a = b;
        this.b = hcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hcb hcbVar = this.b;
        switch (b) {
            case 0:
                hcbVar.b();
                return;
            default:
                hcbVar.b();
                return;
        }
    }
}
