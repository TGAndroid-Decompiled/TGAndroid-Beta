package defpackage;
public final class sxa implements Runnable {
    public final byte a;
    public final wza b;

    public sxa(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.V1();
                return;
            case 1:
                wzaVar.onBackPressed();
                return;
            default:
                new xg5(wzaVar.getContext()).show();
                return;
        }
    }
}
