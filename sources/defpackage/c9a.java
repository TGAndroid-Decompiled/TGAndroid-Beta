package defpackage;
public final class c9a implements Runnable {
    public final byte a;
    public final hba b;
    public final e5d c;

    public c9a(hba hbaVar, e5d e5dVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = e5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e5d e5dVar = this.c;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.getMessagesController().a4(e5dVar.pts, e5dVar.pts_count, e5dVar.message.peer_id.channel_id);
                return;
            default:
                hbaVar.getMessagesController().a4(e5dVar.pts, e5dVar.pts_count, e5dVar.message.peer_id.channel_id);
                return;
        }
    }
}
