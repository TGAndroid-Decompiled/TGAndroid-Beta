package defpackage;
public final class fo8 implements Runnable {
    public final byte a;
    public final adf b;

    public fo8(adf adfVar, byte b) {
        this.a = b;
        this.b = adfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        adf adfVar = this.b;
        switch (b) {
            case 0:
                adfVar.A0();
                return;
            case 1:
                adfVar.p0();
                return;
            default:
                adfVar.onFirstFrameRendered();
                return;
        }
    }
}
