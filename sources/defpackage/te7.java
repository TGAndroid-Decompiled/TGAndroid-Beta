package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class te7 implements RequestDelegate {
    public final byte a = 2;
    public final int b;
    public final boolean c;
    public final zr7 d;
    public final Object e;
    public final Object f;

    public te7(yg7 yg7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = yg7Var;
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
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                yg7 yg7Var = (yg7) zr7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                yg7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    oj7 messagesStorage = yg7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.e2(j, arrayList, !this.c, -1, 0, false, null);
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                ol.d3(new z55((wq7) zr7Var, (tq7) obj2, this.b, (String) obj, this.c, tLObject, (byte) 1));
                return;
            default:
                ol.d3(new z55((je8) zr7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj, (byte) 2));
                return;
        }
    }

    public te7(wq7 wq7Var, tq7 tq7Var, int i, String str, boolean z) {
        this.d = wq7Var;
        this.e = tq7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public te7(je8 je8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = je8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
