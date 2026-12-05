package defpackage;
public final class ay0 implements Runnable {
    public final byte a;
    public final wsa b;

    public ay0(wsa wsaVar, byte b) {
        this.a = b;
        this.b = wsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wsa wsaVar = this.b;
        switch (b) {
            case 0:
                wsaVar.a(true);
                return;
            case 1:
                wsaVar.a(true);
                return;
            case 2:
                if (!wsaVar.I && wsaVar.W) {
                    wsaVar.c();
                    return;
                }
                return;
            default:
                wsaVar.a(true);
                return;
        }
    }
}
