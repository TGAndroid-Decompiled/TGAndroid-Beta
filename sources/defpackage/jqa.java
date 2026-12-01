package defpackage;
public final class jqa implements Runnable {
    public final byte a;
    public final era b;

    public jqa(era eraVar, byte b) {
        this.a = b;
        this.b = eraVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        era eraVar = this.b;
        switch (b) {
            case 0:
                eraVar.setVisibility(8);
                return;
            default:
                eraVar.setVisibility(8);
                return;
        }
    }
}
