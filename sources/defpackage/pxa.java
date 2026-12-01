package defpackage;
public final class pxa implements Runnable {
    public final byte a;
    public final tza b;

    public pxa(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.V1();
                return;
            case 1:
                tzaVar.onBackPressed();
                return;
            default:
                new wg5(tzaVar.getContext()).show();
                return;
        }
    }
}
