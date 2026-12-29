package defpackage;
public final class tfb implements Runnable {
    public final byte a;
    public final wfb b;

    public tfb(wfb wfbVar, byte b) {
        this.a = b;
        this.b = wfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wfb wfbVar = this.b;
        switch (b) {
            case 0:
                wfbVar.e();
                return;
            default:
                wfbVar.b();
                return;
        }
    }
}
