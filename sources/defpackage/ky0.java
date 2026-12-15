package defpackage;
public final class ky0 implements Runnable {
    public final byte a;
    public final nva b;

    public ky0(nva nvaVar, byte b) {
        this.a = b;
        this.b = nvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nva nvaVar = this.b;
        switch (b) {
            case 0:
                nvaVar.a(true);
                return;
            case 1:
                nvaVar.a(true);
                return;
            case 2:
                nvaVar.a(true);
                return;
            case 3:
                if (!nvaVar.I && nvaVar.W) {
                    nvaVar.c();
                    return;
                }
                return;
            default:
                nvaVar.a(true);
                return;
        }
    }
}
