package defpackage;
public final class uvb implements Runnable {
    public final byte a;
    public final bwb b;

    public uvb(bwb bwbVar, byte b) {
        this.a = b;
        this.b = bwbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bwb bwbVar = this.b;
        switch (b) {
            case 0:
                bwbVar.b(false);
                return;
            case 1:
                bwbVar.c();
                return;
            default:
                bwbVar.b(false);
                return;
        }
    }
}
