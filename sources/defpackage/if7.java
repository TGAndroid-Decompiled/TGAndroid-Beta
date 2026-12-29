package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class if7 implements RequestDelegate {
    public final byte a;
    public final mk7 b;
    public final long c;
    public final long d;

    public if7(mk7 mk7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = mk7Var;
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
                mk7 mk7Var = this.b;
                if (tL_error == null) {
                    rcd rcdVar = (rcd) tLObject;
                    mk7Var.a4(rcdVar.pts, rcdVar.pts_count, j2);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            default:
                mk7 mk7Var2 = this.b;
                if (tLObject != null) {
                    ofd ofdVar = (ofd) tLObject;
                    if (!ofdVar.dialogs.isEmpty()) {
                        ydd yddVar = new ydd();
                        yddVar.dialogs.addAll(ofdVar.dialogs);
                        yddVar.messages.addAll(ofdVar.messages);
                        yddVar.users.addAll(ofdVar.users);
                        yddVar.chats.addAll(ofdVar.chats);
                        mk7Var2.Y3(yddVar, null, null, ((q0c) ofdVar.dialogs.get(0)).folder_id, 0, 1, mk7Var2.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    mk7Var2.getMessagesStorage().w1(j2);
                }
                mk7Var2.Y0.e(j);
                return;
        }
    }
}
