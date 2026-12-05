package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ff7 implements RequestDelegate {
    public final byte a = 0;
    public final int b;
    public final boolean c;
    public final nt7 d;
    public final Object e;
    public final Object f;

    public ff7(kh7 kh7Var, int i, TLRPC.Chat chat, TLRPC.User user, boolean z) {
        this.d = kh7Var;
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
        nt7 nt7Var = this.d;
        switch (b) {
            case 0:
                kh7 kh7Var = (kh7) nt7Var;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                kh7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    ak7 messagesStorage = kh7Var.getMessagesStorage();
                    if (chat != null) {
                        j = -chat.id;
                    } else {
                        j = user.id;
                    }
                    messagesStorage.f2(j, arrayList, !this.c, -1, 0, false, null);
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                pl.e3(new j65((lr7) nt7Var, tLObject, (hr7) obj2, this.b, (String) obj, this.c));
                return;
            default:
                pl.e3(new j65((sf8) nt7Var, (String) obj2, this.b, tLObject, this.c, (TLRPC.User) obj));
                return;
        }
    }

    public ff7(lr7 lr7Var, hr7 hr7Var, int i, String str, boolean z) {
        this.d = lr7Var;
        this.e = hr7Var;
        this.b = i;
        this.f = str;
        this.c = z;
    }

    public ff7(sf8 sf8Var, String str, int i, boolean z, TLRPC.User user) {
        this.d = sf8Var;
        this.e = str;
        this.b = i;
        this.c = z;
        this.f = user;
    }
}
