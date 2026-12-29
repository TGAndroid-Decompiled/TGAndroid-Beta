package defpackage;
public final class hfa implements Runnable {
    public final byte a;
    public final oha b;
    public final wyc c;

    public hfa(oha ohaVar, wyc wycVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = wycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wyc wycVar = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.getMessagesController().a4(wycVar.pts, wycVar.pts_count, wycVar.message.peer_id.channel_id);
                return;
            default:
                ohaVar.getMessagesController().a4(wycVar.pts, wycVar.pts_count, wycVar.message.peer_id.channel_id);
                return;
        }
    }
}
