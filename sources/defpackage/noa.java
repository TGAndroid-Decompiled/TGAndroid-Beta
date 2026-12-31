package defpackage;
public final class noa implements Runnable {
    public final byte a;
    public final kpa b;

    public noa(kpa kpaVar, byte b) {
        this.a = b;
        this.b = kpaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kpa kpaVar = this.b;
        switch (b) {
            case 0:
                kpaVar.setVisibility(8);
                return;
            default:
                kpaVar.setVisibility(8);
                return;
        }
    }
}
