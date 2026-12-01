package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class be7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final kr7 d;
    public final Object e;
    public final Object f;

    public be7(fg7 fg7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = fg7Var;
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
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                fg7 fg7Var = (fg7) kr7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                fg7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    vi7 messagesStorage = fg7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.e2(j, arrayList, !this.c, -1, 0, false, null);
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                gl.d3(new f55((hq7) kr7Var, (eq7) obj2, this.b, (String) obj, this.c, tLObject, (byte) 1));
                return;
            default:
                gl.d3(new f55((ud8) kr7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj, (byte) 2));
                return;
        }
    }

    public be7(hq7 hq7Var, eq7 eq7Var, int i, String str, boolean z) {
        this.d = hq7Var;
        this.e = eq7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public be7(ud8 ud8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = ud8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
