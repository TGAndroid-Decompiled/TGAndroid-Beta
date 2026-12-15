package defpackage;
public final class cva implements Runnable {
    public final byte a;
    public final yva b;

    public cva(yva yvaVar, byte b) {
        this.a = b;
        this.b = yvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yva yvaVar = this.b;
        switch (b) {
            case 0:
                yvaVar.setVisibility(8);
                return;
            default:
                yvaVar.setVisibility(8);
                return;
        }
    }
}
