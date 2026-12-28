package defpackage;
public final class ioe implements Runnable {
    public final byte a;
    public final ooe b;

    public ioe(ooe ooeVar, byte b) {
        this.a = b;
        this.b = ooeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ooe ooeVar = this.b;
        switch (b) {
            case 0:
                ooeVar.b(false);
                return;
            case 1:
                ooeVar.c();
                return;
            default:
                ooeVar.b(false);
                return;
        }
    }
}
