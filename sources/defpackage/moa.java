package defpackage;
public final class moa implements Runnable {
    public final byte a;
    public final ooa b;

    public moa(ooa ooaVar, byte b) {
        this.a = b;
        this.b = ooaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ooa ooaVar = this.b;
        switch (b) {
            case 0:
                ooaVar.post(new moa(ooaVar, (byte) 1));
                return;
            default:
                ooaVar.c0.N0 = true;
                ooaVar.I.clear();
                ooaVar.J.clear();
                ooaVar.K.clear();
                ooaVar.invalidate();
                return;
        }
    }
}
