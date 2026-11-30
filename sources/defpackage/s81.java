package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class s81 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public s81(byte b, Object obj, boolean z) {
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
                k91 k91Var = (k91) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    k91Var.getMessagesController().Y3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        k91Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new s81((byte) 0, k91Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                hl.d3(new jc7((mu1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                n92 n92Var = (n92) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    n92Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new vec((byte) 11, n92Var, z));
                    return;
                }
                hl.d3(new i92(n92Var, (byte) 3));
                return;
            case 3:
                hl.d3(new lg((ca2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                hl.d3(new jc7((bv4) obj, tLObject, z, (byte) 21));
                return;
            case 5:
                hl.d3(new lg((ff5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                ef7 ef7Var = (ef7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                ef7Var.D0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    ef7Var.Y3(updates, false);
                    return;
                }
                return;
            case 7:
                hl.d3(new vd7((w38) obj, tL_error, tLObject, this.b, (byte) 7));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                hl.d3(new vd7(pVar, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 9:
                hl.d3(new h98((ba8) obj, tL_error, tLObject, z));
                return;
            case 10:
                qc8 qc8Var = (qc8) obj;
                if (tLObject != null) {
                    hl.d3(new bu6(qc8Var, tLObject, z, (byte) 11));
                    return;
                }
                return;
            case 11:
                nbc nbcVar = (nbc) obj;
                nbcVar.getClass();
                hl.d3(new vd7(nbcVar, tL_error, tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                hl.d3(new f0d((WallpapersListActivity) obj, tLObject, z, (byte) 0));
                return;
        }
    }
}
