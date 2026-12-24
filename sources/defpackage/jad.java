package defpackage;
public final class jad implements Runnable {
    public final byte a;
    public final oad b;
    public final int c;

    public jad(oad oadVar, int i, byte b) {
        this.a = b;
        this.b = oadVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oad oadVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new jad(oadVar, i, (byte) 2));
                return;
            case 1:
                cn.g3(new jad(oadVar, i, (byte) 3));
                return;
            case 2:
                oadVar.c(i);
                return;
            default:
                oadVar.a(i);
                return;
        }
    }
}
