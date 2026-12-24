package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ii7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final TLRPC.User d;
    public final tw7 e;
    public final Object f;

    public ii7(pk7 pk7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.e = pk7Var;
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
        tw7 tw7Var = this.e;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) tw7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                pk7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    en7 messagesStorage = pk7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = this.d.id;
                    }
                    messagesStorage.i2(j, arrayList, !this.c, -1, 0, false, null);
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                bm.g3(new x85((rj8) tw7Var, (String) obj, this.b, tLObject, this.c, this.d));
                return;
        }
    }

    public ii7(rj8 rj8Var, String str, int i, boolean z, TLRPC.User user) {
        this.e = rj8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = user;
    }
}
