package defpackage;
public final class gma implements Runnable {
    public final byte a;
    public final bqa b;
    public final int c;

    public gma(bqa bqaVar, int i, byte b) {
        this.a = b;
        this.b = bqaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bqa bqaVar = this.b;
        switch (b) {
            case 0:
                bqaVar.Y0(i, bqaVar.m1, bqaVar.y1);
                return;
            case 1:
                bqaVar.r1(i, false);
                return;
            case 2:
                bqaVar.s1(i);
                return;
            case 3:
                bqaVar.Z0(i, bqaVar.m1, bqaVar.y1);
                return;
            default:
                bqaVar.s1(i);
                return;
        }
    }
}
