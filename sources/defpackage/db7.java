package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class db7 implements RequestDelegate {
    public final byte a;
    public final gg7 b;
    public final long c;
    public final long d;

    public db7(gg7 gg7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        switch (b) {
            case 0:
                gg7 gg7Var = this.b;
                if (jxbVar == null) {
                    xkd xkdVar = (xkd) tLObject;
                    gg7Var.a4(xkdVar.pts, xkdVar.pts_count, j2);
                }
                if (j != 0) {
                    gg7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            default:
                gg7 gg7Var2 = this.b;
                if (tLObject != null) {
                    ynd yndVar = (ynd) tLObject;
                    if (!yndVar.dialogs.isEmpty()) {
                        fmd fmdVar = new fmd();
                        fmdVar.dialogs.addAll(yndVar.dialogs);
                        fmdVar.messages.addAll(yndVar.messages);
                        fmdVar.users.addAll(yndVar.users);
                        fmdVar.chats.addAll(yndVar.chats);
                        gg7Var2.Y3(fmdVar, null, null, ((evb) yndVar.dialogs.get(0)).folder_id, 0, 1, gg7Var2.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    gg7Var2.getMessagesStorage().w1(j2);
                }
                gg7Var2.Y0.e(j);
                return;
        }
    }
}
