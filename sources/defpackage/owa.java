package defpackage;
public final class owa implements Runnable {
    public final byte a;
    public final sya b;

    public owa(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.b2();
                return;
            case 1:
                syaVar.onBackPressed();
                return;
            default:
                new zf5(syaVar.getContext()).show();
                return;
        }
    }
}
