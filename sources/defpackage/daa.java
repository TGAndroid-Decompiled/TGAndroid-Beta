package defpackage;

import org.telegram.tgnet.tl.TL_update;
public final class daa implements Runnable {
    public final byte a;
    public final oca b;
    public final TL_update.TL_updateNewMessage c;

    public daa(oca ocaVar, TL_update.TL_updateNewMessage tL_updateNewMessage, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = tL_updateNewMessage;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_update.TL_updateNewMessage tL_updateNewMessage = this.c;
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                ocaVar.getMessagesController().W3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
            case 1:
                ocaVar.getMessagesController().W3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
            default:
                ocaVar.getMessagesController().W3(tL_updateNewMessage.pts, -1, tL_updateNewMessage.pts_count);
                return;
        }
    }
}
