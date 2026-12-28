package defpackage;
public final class sna implements Runnable {
    public final byte a;
    public final uqa b;
    public final int c;

    public sna(uqa uqaVar, int i, byte b) {
        this.a = b;
        this.b = uqaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                uqaVar.b1(i, uqaVar.c1, uqaVar.k1);
                return;
            case 1:
                uqaVar.u1(i, false);
                return;
            case 2:
                uqaVar.v1(i);
                return;
            case 3:
                uqaVar.c1(i, uqaVar.c1, uqaVar.k1);
                return;
            default:
                uqaVar.v1(i);
                return;
        }
    }
}
