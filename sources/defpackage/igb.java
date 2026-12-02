package defpackage;
public final class igb implements Runnable {
    public final byte a;
    public final ohb b;

    public igb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.j0(false);
                ohbVar.f2 = null;
                return;
            case 1:
                ohbVar.j0(false);
                ohbVar.f2 = null;
                return;
            default:
                ohbVar.T();
                return;
        }
    }
}
