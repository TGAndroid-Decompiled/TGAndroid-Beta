package defpackage;
public final class tvc implements Runnable {
    public final byte a;
    public final uvc b;

    public tvc(uvc uvcVar, byte b) {
        this.a = b;
        this.b = uvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uvc uvcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new tvc(uvcVar, (byte) 1));
                return;
            default:
                uvcVar.a();
                return;
        }
    }
}
