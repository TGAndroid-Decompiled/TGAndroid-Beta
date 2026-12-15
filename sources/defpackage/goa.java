package defpackage;
public final class goa implements Runnable {
    public final byte a;
    public final ioa b;

    public goa(ioa ioaVar, byte b) {
        this.a = b;
        this.b = ioaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ioa ioaVar = this.b;
        switch (b) {
            case 0:
                ioaVar.post(new goa(ioaVar, (byte) 1));
                return;
            default:
                ioaVar.c0.N0 = true;
                ioaVar.I.clear();
                ioaVar.J.clear();
                ioaVar.K.clear();
                ioaVar.invalidate();
                return;
        }
    }
}
