package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uc7 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final kp7 d;
    public final Object e;
    public final Object f;

    public uc7(ye7 ye7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = ye7Var;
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
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                ye7 ye7Var = (ye7) kp7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ye7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    nh7 messagesStorage = ye7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.e2(j, arrayList, !this.c, -1, 0, false, null);
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                hm.c3(new j45((qo7) kp7Var, (oo7) obj2, this.b, (String) obj, this.c, tLObject, (byte) 1));
                return;
            default:
                hm.c3(new j45((sb8) kp7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj, (byte) 2));
                return;
        }
    }

    public uc7(qo7 qo7Var, oo7 oo7Var, int i, String str, boolean z) {
        this.d = qo7Var;
        this.e = oo7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public uc7(sb8 sb8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = sb8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
