package defpackage;
public final class nva implements Runnable {
    public final byte a;
    public final sxa b;

    public nva(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.b2();
                return;
            case 1:
                sxaVar.onBackPressed();
                return;
            default:
                new qf5(sxaVar.getContext()).show();
                return;
        }
    }
}
