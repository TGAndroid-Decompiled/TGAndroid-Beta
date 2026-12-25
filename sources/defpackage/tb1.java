package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_deletePhoneCallHistory;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class tb1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public tb1(byte b, Object obj, boolean z) {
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
                kc1 kc1Var = (kc1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    kc1Var.getMessagesController().e4(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLMethod_messages_deletePhoneCallHistory tLMethod_messages_deletePhoneCallHistory = new TLMethod_messages_deletePhoneCallHistory();
                        tLMethod_messages_deletePhoneCallHistory.revoke = z;
                        kc1Var.getConnectionsManager().sendRequest(tLMethod_messages_deletePhoneCallHistory, new tb1((byte) 0, kc1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cn.g3(new jn7((gx1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                id2 id2Var = (id2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    id2Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new xuc((byte) 11, id2Var, z));
                    return;
                }
                cn.g3(new bd2(id2Var, (byte) 4));
                return;
            case 3:
                cn.g3(new gi((xd2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                cn.g3(new jn7((f35) obj, tLObject, z, (byte) 22));
                return;
            case 5:
                cn.g3(new gi((kp5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                cq7 cq7Var = (cq7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                cq7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    cq7Var.e4(updates, false);
                    return;
                }
                return;
            case 7:
                cn.g3(new fp7((Object) ((mg8) obj), (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                cn.g3(new fp7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                return;
            case 9:
                cn.g3(new m98((rm8) obj, tL_error, tLObject, z));
                return;
            case 10:
                gp8 gp8Var = (gp8) obj;
                if (tLObject != null) {
                    cn.g3(new r47(gp8Var, tLObject, z, (byte) 12));
                    return;
                }
                return;
            case 11:
                lrc lrcVar = (lrc) obj;
                lrcVar.getClass();
                cn.g3(new fp7((Object) lrcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                cn.g3(new wqc((WallpapersListActivity) obj, tLObject, z, (byte) 6));
                return;
        }
    }
}
