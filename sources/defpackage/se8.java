package defpackage;
public final class se8 implements Runnable {
    public final byte a;
    public final yjb b;

    public se8(yjb yjbVar, byte b) {
        this.a = b;
        this.b = yjbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjb yjbVar = this.b;
        switch (b) {
            case 0:
                yjbVar.dismiss();
                return;
            case 1:
                yjbVar.dismiss();
                return;
            default:
                yjbVar.onBackPressed();
                return;
        }
    }
}
