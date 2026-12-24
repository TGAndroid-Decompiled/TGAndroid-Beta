package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_deletePhoneCallHistory;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class vb1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public vb1(byte b, Object obj, boolean z) {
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
                mc1 mc1Var = (mc1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    mc1Var.getMessagesController().d4(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLMethod_messages_deletePhoneCallHistory tLMethod_messages_deletePhoneCallHistory = new TLMethod_messages_deletePhoneCallHistory();
                        tLMethod_messages_deletePhoneCallHistory.revoke = z;
                        mc1Var.getConnectionsManager().sendRequest(tLMethod_messages_deletePhoneCallHistory, new vb1((byte) 0, mc1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cn.g3(new xn7((ix1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                jd2 jd2Var = (jd2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    jd2Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new gwc((byte) 11, jd2Var, z));
                    return;
                }
                cn.g3(new dd2(jd2Var, (byte) 4));
                return;
            case 3:
                cn.g3(new gi((yd2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                cn.g3(new xn7((h35) obj, tLObject, z, (byte) 22));
                return;
            case 5:
                cn.g3(new gi((op5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                pq7 pq7Var = (pq7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                pq7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    pq7Var.d4(updates, false);
                    return;
                }
                return;
            case 7:
                cn.g3(new sp7((Object) ((mh8) obj), (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                cn.g3(new sp7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                return;
            case 9:
                cn.g3(new r98((rn8) obj, tL_error, tLObject, z));
                return;
            case 10:
                gq8 gq8Var = (gq8) obj;
                if (tLObject != null) {
                    cn.g3(new f57(gq8Var, tLObject, z, (byte) 12));
                    return;
                }
                return;
            case 11:
                usc uscVar = (usc) obj;
                uscVar.getClass();
                cn.g3(new sp7((Object) uscVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                cn.g3(new fsc((WallpapersListActivity) obj, tLObject, z, (byte) 6));
                return;
        }
    }
}
