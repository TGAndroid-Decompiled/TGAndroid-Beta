package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_deletePhoneCallHistory;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class ca1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ca1(byte b, Object obj, boolean z) {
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
                ta1 ta1Var = (ta1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    ta1Var.getMessagesController().b4(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLMethod_messages_deletePhoneCallHistory tLMethod_messages_deletePhoneCallHistory = new TLMethod_messages_deletePhoneCallHistory();
                        tLMethod_messages_deletePhoneCallHistory.revoke = z;
                        ta1Var.getConnectionsManager().sendRequest(tLMethod_messages_deletePhoneCallHistory, new ca1((byte) 0, ta1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                bm.g3(new vh7((jv1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                eb2 eb2Var = (eb2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    eb2Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new ync((byte) 11, eb2Var, z));
                    return;
                }
                bm.g3(new ya2(eb2Var, (byte) 4));
                return;
            case 3:
                bm.g3(new fh((tb2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                bm.g3(new vh7((gy4) obj, tLObject, z, (byte) 21));
                return;
            case 5:
                bm.g3(new fh((zj5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                pk7 pk7Var = (pk7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                pk7Var.F0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    pk7Var.b4(updates, false);
                    return;
                }
                return;
            case 7:
                bm.g3(new sj7((Object) ((za8) obj), (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                bm.g3(new sj7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                return;
            case 9:
                bm.g3(new w38((dh8) obj, tL_error, tLObject, z));
                return;
            case 10:
                rj8 rj8Var = (rj8) obj;
                if (tLObject != null) {
                    bm.g3(new kz6(rj8Var, tLObject, z, (byte) 11));
                    return;
                }
                return;
            case 11:
                lkc lkcVar = (lkc) obj;
                lkcVar.getClass();
                bm.g3(new sj7((Object) lkcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                bm.g3(new xrc((WallpapersListActivity) obj, tLObject, z, (byte) 4));
                return;
        }
    }
}
