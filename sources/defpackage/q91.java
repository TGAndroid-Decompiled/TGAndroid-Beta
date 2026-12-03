package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class q91 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public q91(byte b, Object obj, boolean z) {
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
                ia1 ia1Var = (ia1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    ia1Var.getMessagesController().X3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        ia1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new q91((byte) 0, ia1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ol.d3(new ce7((lv1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                ua2 ua2Var = (ua2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ua2Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new wgc((byte) 11, ua2Var, z));
                    return;
                }
                ol.d3(new pa2(ua2Var, (byte) 3));
                return;
            case 3:
                ol.d3(new sg((jb2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                ol.d3(new ce7((qw4) obj, tLObject, z, (byte) 21));
                return;
            case 5:
                ol.d3(new sg((wg5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                yg7 yg7Var = (yg7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                yg7Var.D0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    yg7Var.X3(updates, false);
                    return;
                }
                return;
            case 7:
                ol.d3(new pf7((p58) obj, tL_error, tLObject, this.b, (byte) 7));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                ol.d3(new pf7(pVar, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 9:
                ol.d3(new ab8((vb8) obj, tL_error, tLObject, z));
                return;
            case 10:
                je8 je8Var = (je8) obj;
                if (tLObject != null) {
                    ol.d3(new rv6(je8Var, tLObject, z, (byte) 11));
                    return;
                }
                return;
            case 11:
                odc odcVar = (odc) obj;
                odcVar.getClass();
                ol.d3(new pf7(odcVar, tL_error, tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                ol.d3(new h2d((WallpapersListActivity) obj, tLObject, z, (byte) 0));
                return;
        }
    }
}
