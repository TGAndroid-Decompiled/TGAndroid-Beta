package defpackage;
public final class kob implements Runnable {
    public final byte a;
    public final nob b;

    public kob(nob nobVar, byte b) {
        this.a = b;
        this.b = nobVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nob nobVar = this.b;
        switch (b) {
            case 0:
                nobVar.u = false;
                nobVar.w = true;
                v28.f(nobVar.c).k(336, nobVar, Boolean.FALSE);
                return;
            case 1:
                nobVar.z = false;
                return;
            case 2:
                nobVar.k.clear();
                nobVar.d(true);
                return;
            default:
                v28.f(nobVar.c).k(336, nobVar);
                return;
        }
    }
}
