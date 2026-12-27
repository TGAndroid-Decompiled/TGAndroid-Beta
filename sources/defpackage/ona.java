package defpackage;
public final class ona implements Runnable {
    public final byte a;
    public final wpa b;
    public final edc c;

    public ona(wpa wpaVar, edc edcVar, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = edcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        edc edcVar = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.getMessagesController().d4(edcVar.pts, -1, edcVar.pts_count);
                return;
            case 1:
                wpaVar.getMessagesController().d4(edcVar.pts, -1, edcVar.pts_count);
                return;
            default:
                wpaVar.getMessagesController().d4(edcVar.pts, -1, edcVar.pts_count);
                return;
        }
    }
}
