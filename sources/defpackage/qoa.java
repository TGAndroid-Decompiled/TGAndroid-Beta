package defpackage;
public final class qoa implements Runnable {
    public final byte a;
    public final nsa b;
    public final int c;

    public qoa(nsa nsaVar, int i, byte b) {
        this.a = b;
        this.b = nsaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                nsaVar.Y0(i, nsaVar.m1, nsaVar.y1);
                return;
            case 1:
                nsaVar.r1(i, false);
                return;
            case 2:
                nsaVar.s1(i);
                return;
            case 3:
                nsaVar.Z0(i, nsaVar.m1, nsaVar.y1);
                return;
            default:
                nsaVar.s1(i);
                return;
        }
    }
}
