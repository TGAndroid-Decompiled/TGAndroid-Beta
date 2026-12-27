package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fl7 implements RequestDelegate {
    public final byte a;
    public final kq7 b;
    public final long c;
    public final long d;

    public fl7(kq7 kq7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        switch (b) {
            case 0:
                kq7 kq7Var = this.b;
                if (tL_error == null) {
                    ukc ukcVar = (ukc) tLObject;
                    kq7Var.c4(ukcVar.pts, ukcVar.pts_count, j2);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            default:
                kq7 kq7Var2 = this.b;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (!tL_messages_peerDialogs.dialogs.isEmpty()) {
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                        tL_messages_dialogs.messages.addAll(tL_messages_peerDialogs.messages);
                        tL_messages_dialogs.users.addAll(tL_messages_peerDialogs.users);
                        tL_messages_dialogs.chats.addAll(tL_messages_peerDialogs.chats);
                        kq7Var2.a4(tL_messages_dialogs, null, null, ((TLRPC.TL_dialog) tL_messages_peerDialogs.dialogs.get(0)).folder_id, 0, 1, kq7Var2.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    kq7Var2.getMessagesStorage().v1(j2);
                }
                kq7Var2.Y0.e(j);
                return;
        }
    }
}
