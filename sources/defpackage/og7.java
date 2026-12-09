package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class og7 implements RequestDelegate {
    public final byte a = 2;
    public final int b;
    public final boolean c;
    public final zu7 d;
    public final Object e;
    public final Object f;

    public og7(xi7 xi7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = xi7Var;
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
        zu7 zu7Var = this.d;
        switch (b) {
            case 0:
                xi7 xi7Var = (xi7) zu7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                xi7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    ml7 messagesStorage = xi7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.f2(j, arrayList, !this.c, -1, 0, false, null);
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                bm.f3(new v75((zs7) zu7Var, tLObject, (vs7) obj2, this.b, (String) obj, this.c));
                return;
            default:
                bm.f3(new v75((eh8) zu7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                return;
        }
    }

    public og7(zs7 zs7Var, vs7 vs7Var, int i, String str, boolean z) {
        this.d = zs7Var;
        this.e = vs7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public og7(eh8 eh8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = eh8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
