package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ni7 implements RequestDelegate {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final k2d d;
    public final ax7 e;
    public final Object f;

    public ni7(mk7 mk7Var, int i, bxb bxbVar, k2d k2dVar, boolean z) {
        this.e = mk7Var;
        this.b = i;
        this.f = bxbVar;
        this.d = k2dVar;
        this.c = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        long j;
        byte b = this.a;
        Object obj = this.f;
        ax7 ax7Var = this.e;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) ax7Var;
                bxb bxbVar = (bxb) obj;
                mk7Var.getClass();
                if (tL_error == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    cn7 messagesStorage = mk7Var.getMessagesStorage();
                    if (bxbVar != null) {
                        j = -bxbVar.id;
                    } else {
                        j = this.d.id;
                    }
                    messagesStorage.k2(j, arrayList, !this.c, -1, 0, false, null);
                    mk7Var.d4((y1d) tLObject, false);
                    return;
                }
                return;
            default:
                nm.h3(new da5((kj8) ax7Var, (String) obj, this.b, tLObject, this.c, this.d));
                return;
        }
    }

    public ni7(kj8 kj8Var, String str, int i, boolean z, k2d k2dVar) {
        this.e = kj8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = k2dVar;
    }
}
