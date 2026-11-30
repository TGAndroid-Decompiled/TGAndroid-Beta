package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ad7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final hq7 d;
    public final Object e;
    public final Object f;

    public ad7(ef7 ef7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ef7Var;
        this.b = i;
        this.e = chat;
        this.f = user;
        this.c = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                ef7 ef7Var = (ef7) hq7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ef7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    uh7 messagesStorage = ef7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.e2(j, arrayList, !this.c, -1, 0, false, null);
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                hl.d3(new i45((ep7) hq7Var, (bp7) obj2, this.b, (String) obj, this.c, tLObject, (byte) 1));
                return;
            default:
                hl.d3(new i45((qc8) hq7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj, (byte) 2));
                return;
        }
    }

    public ad7(ep7 ep7Var, bp7 bp7Var, int i, String str, boolean z) {
        this.d = ep7Var;
        this.e = bp7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public ad7(qc8 qc8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = qc8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
