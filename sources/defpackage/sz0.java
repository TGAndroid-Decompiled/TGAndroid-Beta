package defpackage;
public final class sz0 implements Runnable {
    public final byte a;
    public final w4b b;

    public sz0(w4b w4bVar, byte b) {
        this.a = b;
        this.b = w4bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w4b w4bVar = this.b;
        switch (b) {
            case 0:
                w4bVar.a(true);
                return;
            case 1:
                w4bVar.a(true);
                return;
            case 2:
                w4bVar.a(true);
                return;
            case 3:
                if (!w4bVar.L && w4bVar.c0) {
                    w4bVar.e();
                    return;
                }
                return;
            default:
                w4bVar.a(true);
                return;
        }
    }
}
