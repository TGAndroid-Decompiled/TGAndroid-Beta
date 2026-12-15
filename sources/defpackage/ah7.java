package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ah7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final nv7 d;
    public final Object e;
    public final Object f;

    public ah7(lj7 lj7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = lj7Var;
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
        nv7 nv7Var = this.d;
        switch (b) {
            case 0:
                lj7 lj7Var = (lj7) nv7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                lj7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    zl7 messagesStorage = lj7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.i2(j, arrayList, !this.c, -1, 0, false, null);
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                bm.f3(new m85((mt7) nv7Var, tLObject, (it7) obj2, this.b, (String) obj, this.c));
                return;
            default:
                bm.f3(new m85((zh8) nv7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                return;
        }
    }

    public ah7(mt7 mt7Var, it7 it7Var, int i, String str, boolean z) {
        this.d = mt7Var;
        this.e = it7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public ah7(zh8 zh8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = zh8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
