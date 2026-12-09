package defpackage;
public final class rvc implements Runnable {
    public final byte a;
    public final wvc b;
    public final int c;

    public rvc(wvc wvcVar, int i, byte b) {
        this.a = b;
        this.b = wvcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wvc wvcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new rvc(wvcVar, i, (byte) 2));
                return;
            case 1:
                bm.f3(new rvc(wvcVar, i, (byte) 3));
                return;
            case 2:
                wvcVar.c(i);
                return;
            default:
                wvcVar.a(i);
                return;
        }
    }
}
