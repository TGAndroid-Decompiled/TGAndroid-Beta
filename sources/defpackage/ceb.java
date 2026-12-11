package defpackage;
public final class ceb implements Runnable {
    public final byte a;
    public final feb b;

    public ceb(feb febVar, byte b) {
        this.a = b;
        this.b = febVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        feb febVar = this.b;
        switch (b) {
            case 0:
                febVar.u = false;
                febVar.w = true;
                ru7.f(febVar.c).k(332, febVar, Boolean.FALSE);
                return;
            case 1:
                febVar.z = false;
                return;
            case 2:
                febVar.k.clear();
                febVar.d(true);
                return;
            default:
                ru7.f(febVar.c).k(332, febVar);
                return;
        }
    }
}
