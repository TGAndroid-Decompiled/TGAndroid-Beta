package defpackage;
public final class tia implements Runnable {
    public final byte a;
    public final via b;

    public tia(via viaVar, byte b) {
        this.a = b;
        this.b = viaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        via viaVar = this.b;
        switch (b) {
            case 0:
                viaVar.post(new tia(viaVar, (byte) 1));
                return;
            default:
                viaVar.c0.N0 = true;
                viaVar.I.clear();
                viaVar.J.clear();
                viaVar.K.clear();
                viaVar.invalidate();
                return;
        }
    }
}
