package defpackage;
public final class hy0 implements Runnable {
    public final byte a;
    public final yoa b;

    public hy0(yoa yoaVar, byte b) {
        this.a = b;
        this.b = yoaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yoa yoaVar = this.b;
        switch (b) {
            case 0:
                yoaVar.a(true);
                return;
            case 1:
                yoaVar.a(true);
                return;
            case 2:
                yoaVar.a(true);
                return;
            case 3:
                if (!yoaVar.L && yoaVar.c0) {
                    yoaVar.e();
                    return;
                }
                return;
            default:
                yoaVar.a(true);
                return;
        }
    }
}
