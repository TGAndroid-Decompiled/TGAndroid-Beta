package defpackage;
public final class l3c implements Runnable {
    public final byte a;
    public final s3c b;

    public l3c(s3c s3cVar, byte b) {
        this.a = b;
        this.b = s3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s3c s3cVar = this.b;
        switch (b) {
            case 0:
                s3cVar.b(false);
                return;
            case 1:
                s3cVar.c();
                return;
            default:
                s3cVar.b(false);
                return;
        }
    }
}
