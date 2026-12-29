package defpackage;
public final class gfa implements Runnable {
    public final byte a;
    public final oha b;
    public final zyc c;

    public gfa(oha ohaVar, zyc zycVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = zycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zyc zycVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().b4(zycVar.pts, -1, zycVar.pts_count);
                return;
            case 1:
                ohaVar.getMessagesController().b4(zycVar.pts, -1, zycVar.pts_count);
                return;
            default:
                ohaVar.getMessagesController().b4(zycVar.pts, -1, zycVar.pts_count);
                return;
        }
    }
}
