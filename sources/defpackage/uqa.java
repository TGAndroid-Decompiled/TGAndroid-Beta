package defpackage;
public final class uqa implements Runnable {
    public final byte a;
    public final kua b;
    public final int c;

    public uqa(kua kuaVar, int i, byte b) {
        this.a = b;
        this.b = kuaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                kuaVar.a1(i, kuaVar.Z0, kuaVar.h1);
                return;
            case 1:
                kuaVar.t1(i, false);
                return;
            case 2:
                kuaVar.u1(i);
                return;
            case 3:
                kuaVar.b1(i, kuaVar.Z0, kuaVar.h1);
                return;
            default:
                kuaVar.u1(i);
                return;
        }
    }
}
