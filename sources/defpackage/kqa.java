package defpackage;
public final class kqa implements Runnable {
    public final byte a;
    public final mqa b;

    public kqa(mqa mqaVar, byte b) {
        this.a = b;
        this.b = mqaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mqa mqaVar = this.b;
        switch (b) {
            case 0:
                mqaVar.post(new kqa(mqaVar, (byte) 1));
                return;
            default:
                mqaVar.c0.N0 = true;
                mqaVar.I.clear();
                mqaVar.J.clear();
                mqaVar.K.clear();
                mqaVar.invalidate();
                return;
        }
    }
}
