package defpackage;
public final class tuc implements Runnable {
    public final byte a;
    public final uuc b;

    public tuc(uuc uucVar, byte b) {
        this.a = b;
        this.b = uucVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uuc uucVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new tuc(uucVar, (byte) 1));
                return;
            default:
                uucVar.a();
                return;
        }
    }
}
