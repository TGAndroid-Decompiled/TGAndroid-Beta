package defpackage;
public final class hkb implements Runnable {
    public final byte a;
    public final nlb b;

    public hkb(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nlb nlbVar = this.b;
        switch (b) {
            case 0:
                nlbVar.j0(false);
                nlbVar.f2 = null;
                return;
            default:
                nlbVar.T();
                return;
        }
    }
}
