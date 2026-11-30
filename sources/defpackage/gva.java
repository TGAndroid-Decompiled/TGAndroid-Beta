package defpackage;
public final class gva implements Runnable {
    public final byte a;
    public final kxa b;

    public gva(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.b2();
                return;
            case 1:
                kxaVar.onBackPressed();
                return;
            default:
                new ve5(kxaVar.getContext()).show();
                return;
        }
    }
}
