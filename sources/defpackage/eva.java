package defpackage;
public final class eva implements Runnable {
    public final byte a;
    public final bwa b;

    public eva(bwa bwaVar, byte b) {
        this.a = b;
        this.b = bwaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bwa bwaVar = this.b;
        switch (b) {
            case 0:
                bwaVar.setVisibility(8);
                return;
            default:
                bwaVar.setVisibility(8);
                return;
        }
    }
}
