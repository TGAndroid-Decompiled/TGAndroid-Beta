package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class be7 implements RequestDelegate {
    public final byte a;
    public final gj7 b;
    public final long c;
    public final long d;

    public be7(gj7 gj7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gj7Var;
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
                gj7 gj7Var = this.b;
                if (tL_error == null) {
                    x9d x9dVar = (x9d) tLObject;
                    gj7Var.c4(x9dVar.pts, x9dVar.pts_count, j2);
                }
                if (j != 0) {
                    gj7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            default:
                gj7 gj7Var2 = this.b;
                if (tLObject != null) {
                    vcd vcdVar = (vcd) tLObject;
                    if (!vcdVar.dialogs.isEmpty()) {
                        ebd ebdVar = new ebd();
                        ebdVar.dialogs.addAll(vcdVar.dialogs);
                        ebdVar.messages.addAll(vcdVar.messages);
                        ebdVar.users.addAll(vcdVar.users);
                        ebdVar.chats.addAll(vcdVar.chats);
                        gj7Var2.a4(ebdVar, null, null, ((iyb) vcdVar.dialogs.get(0)).folder_id, 0, 1, gj7Var2.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    gj7Var2.getMessagesStorage().v1(j2);
                }
                gj7Var2.Y0.e(j);
                return;
        }
    }
}
