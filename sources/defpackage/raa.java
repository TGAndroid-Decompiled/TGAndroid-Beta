package defpackage;

import org.telegram.tgnet.tl.TL_update;
public final class raa implements Runnable {
    public final byte a;
    public final cda b;
    public final TL_update.TL_updateNewMessage c;

    public raa(cda cdaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = tL_updateNewMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.getMessagesController().V3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
            case 1:
                cdaVar.getMessagesController().V3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
            default:
                cdaVar.getMessagesController().V3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
        }
    }
}
