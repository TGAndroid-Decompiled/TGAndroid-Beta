package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class r91 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public r91(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.Poll poll;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ja1 ja1Var = (ja1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    ja1Var.getMessagesController().Z3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        ja1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new r91((byte) 0, ja1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                pl.e3(new re7((lv1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                ua2 ua2Var = (ua2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ua2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new mic((byte) 11, ua2Var, z));
                    return;
                }
                pl.e3(new pa2(ua2Var, (byte) 3));
                return;
            case 3:
                pl.e3(new tg((jb2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                pl.e3(new re7((bx4) obj, tLObject, z, (byte) 21));
                return;
            case 5:
                pl.e3(new tg((fh5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                kh7 kh7Var = (kh7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                kh7Var.F0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    kh7Var.Z3(updates, false);
                    return;
                }
                return;
            case 7:
                pl.e3(new ag7((a78) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                pl.e3(new ag7(pVar, tL_error, tLObject, this.b, (byte) 11));
                return;
            case 9:
                pl.e3(new bc8((ed8) obj, tL_error, tLObject, z));
                return;
            case 10:
                sf8 sf8Var = (sf8) obj;
                if (tLObject != null) {
                    pl.e3(new dw6(sf8Var, tLObject, z, (byte) 11));
                    return;
                }
                return;
            case 11:
                efc efcVar = (efc) obj;
                efcVar.getClass();
                pl.e3(new ag7(efcVar, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                pl.e3(new htc((WallpapersListActivity) obj, tLObject, z, (byte) 1));
                return;
        }
    }
}
