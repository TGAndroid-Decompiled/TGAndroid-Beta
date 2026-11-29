package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class t91 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public t91(byte b, Object obj, boolean z) {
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
                ka1 ka1Var = (ka1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    ka1Var.getMessagesController().Z3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        ka1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new t91((byte) 0, ka1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                hm.c3(new ec7((jv1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                ja2 ja2Var = (ja2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ja2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new zdc((byte) 11, ja2Var, z));
                    return;
                }
                hm.c3(new ea2(ja2Var, (byte) 3));
                return;
            case 3:
                hm.c3(new lh((ya2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                hm.c3(new ec7((bv4) obj, tLObject, z, (byte) 21));
                return;
            case 5:
                hm.c3(new lh((we5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                ye7 ye7Var = (ye7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                ye7Var.D0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    ye7Var.Z3(updates, false);
                    return;
                }
                return;
            case 7:
                hm.c3(new pd7((z28) obj, tL_error, tLObject, this.b, (byte) 6));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                hm.c3(new pd7(pVar, tL_error, tLObject, this.b, (byte) 8));
                return;
            case 9:
                hm.c3(new kf7((f98) obj, tL_error, tLObject, z));
                return;
            case 10:
                sb8 sb8Var = (sb8) obj;
                if (tLObject != null) {
                    hm.c3(new tt6(sb8Var, tLObject, z, (byte) 11));
                    return;
                }
                return;
            case 11:
                rac racVar = (rac) obj;
                racVar.getClass();
                hm.c3(new pd7(racVar, tL_error, tLObject, this.b, (byte) 18));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                hm.c3(new yyc((WallpapersListActivity) obj, tLObject, z, (byte) 0));
                return;
        }
    }
}
