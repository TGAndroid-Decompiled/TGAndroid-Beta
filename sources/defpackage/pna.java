package defpackage;
public final class pna implements Runnable {
    public final byte a;
    public final wpa b;
    public final bdc c;

    public pna(wpa wpaVar, bdc bdcVar, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = bdcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bdc bdcVar = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.getMessagesController().c4(bdcVar.pts, bdcVar.pts_count, bdcVar.message.peer_id.channel_id);
                return;
            default:
                wpaVar.getMessagesController().c4(bdcVar.pts, bdcVar.pts_count, bdcVar.message.peer_id.channel_id);
                return;
        }
    }
}
