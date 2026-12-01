package defpackage;
public final class ga8 implements Runnable {
    public final byte a;
    public final veb b;

    public ga8(veb vebVar, byte b) {
        this.a = b;
        this.b = vebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        veb vebVar = this.b;
        switch (b) {
            case 0:
                vebVar.dismiss();
                return;
            case 1:
                vebVar.dismiss();
                return;
            default:
                vebVar.onBackPressed();
                return;
        }
    }
}
