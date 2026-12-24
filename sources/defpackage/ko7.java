package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ko7 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final TLRPC.User d;
    public final f38 e;
    public final Object f;

    public ko7(pq7 pq7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.e = pq7Var;
        this.b = i;
        this.f = chat;
        this.d = user;
        this.c = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        Object obj = this.f;
        f38 f38Var = this.e;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) f38Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                pq7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    et7 messagesStorage = pq7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = this.d.id;
                    }
                    messagesStorage.i2(j, arrayList, !this.c, -1, 0, false, null);
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                cn.g3(new me5((gq8) f38Var, (String) obj, this.b, tLObject, this.c, this.d));
                return;
        }
    }

    public ko7(gq8 gq8Var, String str, int i, boolean z, TLRPC.User user) {
        this.e = gq8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = user;
    }
}
