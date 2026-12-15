package defpackage;
public final class koa implements Runnable {
    public final byte a;
    public final moa b;

    public koa(moa moaVar, byte b) {
        this.a = b;
        this.b = moaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        moa moaVar = this.b;
        switch (b) {
            case 0:
                moaVar.post(new koa(moaVar, (byte) 1));
                return;
            default:
                moaVar.c0.N0 = true;
                moaVar.I.clear();
                moaVar.J.clear();
                moaVar.K.clear();
                moaVar.invalidate();
                return;
        }
    }
}
