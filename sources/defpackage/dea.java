package defpackage;

import org.telegram.tgnet.tl.TL_update;
public final class dea implements Runnable {
    public final byte a;
    public final nga b;
    public final TL_update.TL_updateNewChannelMessage c;

    public dea(nga ngaVar, TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = tL_updateNewChannelMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = this.c;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.getMessagesController().W3(tL_updateNewChannelMessage.pts, tL_updateNewChannelMessage.pts_count, tL_updateNewChannelMessage.message.peer_id.channel_id);
                return;
            default:
                ngaVar.getMessagesController().W3(tL_updateNewChannelMessage.pts, tL_updateNewChannelMessage.pts_count, tL_updateNewChannelMessage.message.peer_id.channel_id);
                return;
        }
    }
}
