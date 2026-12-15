package defpackage;
public final class ofb implements Runnable {
    public final byte a;
    public final rfb b;

    public ofb(rfb rfbVar, byte b) {
        this.a = b;
        this.b = rfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rfb rfbVar = this.b;
        switch (b) {
            case 0:
                rfbVar.u = false;
                rfbVar.w = true;
                ov7.f(rfbVar.c).k(332, rfbVar, Boolean.FALSE);
                return;
            case 1:
                rfbVar.z = false;
                return;
            case 2:
                rfbVar.k.clear();
                rfbVar.d(true);
                return;
            default:
                ov7.f(rfbVar.c).k(332, rfbVar);
                return;
        }
    }
}
