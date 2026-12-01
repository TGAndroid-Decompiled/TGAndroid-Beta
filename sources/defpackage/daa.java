package defpackage;

import org.telegram.tgnet.tl.TL_update;
public final class daa implements Runnable {
    public final byte a;
    public final nca b;
    public final TL_update.TL_updateNewChannelMessage c;

    public daa(nca ncaVar, TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = tL_updateNewChannelMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = this.c;
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.getMessagesController().V3(tL_updateNewChannelMessage.pts, tL_updateNewChannelMessage.pts_count, tL_updateNewChannelMessage.message.peer_id.channel_id);
                return;
            default:
                ncaVar.getMessagesController().V3(tL_updateNewChannelMessage.pts, tL_updateNewChannelMessage.pts_count, tL_updateNewChannelMessage.message.peer_id.channel_id);
                return;
        }
    }
}
