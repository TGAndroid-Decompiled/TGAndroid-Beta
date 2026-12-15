package defpackage;
public final class ufb implements Runnable {
    public final byte a;
    public final xfb b;

    public ufb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                xfbVar.u = false;
                xfbVar.w = true;
                uv7.f(xfbVar.c).k(332, xfbVar, Boolean.FALSE);
                return;
            case 1:
                xfbVar.z = false;
                return;
            case 2:
                xfbVar.k.clear();
                xfbVar.d(true);
                return;
            default:
                uv7.f(xfbVar.c).k(332, xfbVar);
                return;
        }
    }
}
