package defpackage;
public final class txa implements Runnable {
    public final byte a;
    public final xza b;

    public txa(xza xzaVar, byte b) {
        this.a = b;
        this.b = xzaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.V1();
                return;
            case 1:
                xzaVar.onBackPressed();
                return;
            default:
                new wg5(xzaVar.getContext()).show();
                return;
        }
    }
}
