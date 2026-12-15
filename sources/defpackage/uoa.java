package defpackage;
public final class uoa implements Runnable {
    public final byte a;
    public final rsa b;
    public final int c;

    public uoa(rsa rsaVar, int i, byte b) {
        this.a = b;
        this.b = rsaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                rsaVar.Y0(i, rsaVar.m1, rsaVar.y1);
                return;
            case 1:
                rsaVar.r1(i, false);
                return;
            case 2:
                rsaVar.s1(i);
                return;
            case 3:
                rsaVar.Z0(i, rsaVar.m1, rsaVar.y1);
                return;
            default:
                rsaVar.s1(i);
                return;
        }
    }
}
