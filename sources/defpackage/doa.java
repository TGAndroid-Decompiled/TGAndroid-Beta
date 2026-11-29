package defpackage;
public final class doa implements Runnable {
    public final byte a;
    public final yoa b;

    public doa(yoa yoaVar, byte b) {
        this.a = b;
        this.b = yoaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yoa yoaVar = this.b;
        switch (b) {
            case 0:
                yoaVar.setVisibility(8);
                return;
            default:
                yoaVar.setVisibility(8);
                return;
        }
    }
}
