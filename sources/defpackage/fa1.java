package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;
public final class fa1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public fa1(byte b, Object obj, boolean z) {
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
                wa1 wa1Var = (wa1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    wa1Var.getMessagesController().Z3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        wa1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new fa1((byte) 0, wa1Var, z));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                bm.f3(new mg7((qv1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                fb2 fb2Var = (fb2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    fb2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new vkc((byte) 11, fb2Var, z));
                    return;
                }
                bm.f3(new za2(fb2Var, (byte) 3));
                return;
            case 3:
                bm.f3(new fh((ub2) obj, tL_error, tLObject, this.b, (byte) 9));
                return;
            case 4:
                bm.f3(new mg7((xx4) obj, tLObject, z, (byte) 21));
                return;
            case 5:
                bm.f3(new fh((jj5) obj, tL_error, tLObject, this.b, (byte) 21));
                return;
            case 6:
                ij7 ij7Var = (ij7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                ij7Var.F0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    ij7Var.Z3(updates, false);
                    return;
                }
                return;
            case 7:
                bm.f3(new ki7((Object) ((e98) obj), (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                return;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                bm.f3(new ki7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                return;
            case 9:
                bm.f3(new ra8((jf8) obj, tL_error, tLObject, z));
                return;
            case 10:
                wh8 wh8Var = (wh8) obj;
                if (tLObject != null) {
                    bm.f3(new ey6(wh8Var, tLObject, z, (byte) 11));
                    return;
                }
                return;
            case 11:
                mhc mhcVar = (mhc) obj;
                mhcVar.getClass();
                bm.f3(new ki7((Object) mhcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                return;
            default:
                bm.f3(new otc((WallpapersListActivity) obj, tLObject, z, (byte) 2));
                return;
        }
    }
}
