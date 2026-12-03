package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ve7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final as7 d;
    public final Object e;
    public final Object f;

    public ve7(ah7 ah7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ah7Var;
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
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ah7 ah7Var = (ah7) as7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ah7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    pj7 messagesStorage = ah7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.f2(j, arrayList, !this.c, -1, 0, false, null);
                    ah7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                pl.e3(new b65((xq7) as7Var, (uq7) obj2, this.b, (String) obj, this.c, tLObject, (byte) 1));
                return;
            default:
                pl.e3(new b65((ke8) as7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj, (byte) 2));
                return;
        }
    }

    public ve7(xq7 xq7Var, uq7 uq7Var, int i, String str, boolean z) {
        this.d = xq7Var;
        this.e = uq7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public ve7(ke8 ke8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = ke8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
