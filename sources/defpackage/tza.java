package defpackage;
public final class tza implements Runnable {
    public final byte a;
    public final uza b;
    public final long c;

    public tza(uza uzaVar, long j, byte b) {
        this.a = b;
        this.b = uzaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uza uzaVar = this.b;
        switch (b) {
            case 0:
                uzaVar.q.c0(uzaVar.b, uzaVar.c, this.c, true, true, uzaVar.n);
                return;
            default:
                uzaVar.q.c0(uzaVar.b, uzaVar.c, this.c, true, true, uzaVar.n);
                return;
        }
    }
}
