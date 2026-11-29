package defpackage;
public final class cqc implements Runnable {
    public final byte a;
    public final hqc b;
    public final int c;

    public cqc(hqc hqcVar, int i, byte b) {
        this.a = b;
        this.b = hqcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hqc hqcVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new cqc(hqcVar, i, (byte) 2));
                return;
            case 1:
                hm.c3(new cqc(hqcVar, i, (byte) 3));
                return;
            case 2:
                hqcVar.c(i);
                return;
            default:
                hqcVar.a(i);
                return;
        }
    }
}
