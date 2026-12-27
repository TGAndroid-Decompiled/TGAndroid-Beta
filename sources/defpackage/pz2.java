package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pz2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public pz2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                b03 b03Var = (b03) obj;
                ArrayList arrayList = b03Var.x;
                if (tL_error == null) {
                    ejc ejcVar = (ejc) tLObject;
                    if (j != 0 && (ejcVar instanceof hjc)) {
                        b03Var.h = true;
                        if (!arrayList.isEmpty() && b03Var.r) {
                            b03Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        b03Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        b03Var.getUserConfig().u(false);
                        an.h3(new gz2(b03Var, (byte) 7));
                        if (a41.a) {
                            mk4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    b03Var.getUserConfig().h = ejcVar.saved_count;
                    b03Var.getUserConfig().u(false);
                    an.h3(new rz2(b03Var, ejcVar.users, 0, ejcVar.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                xp6 xp6Var = (xp6) obj;
                if (tLObject != null) {
                    an.h3(new zo6(xp6Var, tLObject, this.b, (byte) 0));
                    return;
                }
                return;
            case 2:
                lq6 lq6Var = (lq6) obj;
                if (tL_error == null) {
                    an.h3(new zi2(lq6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                an.h3(new zo6((iba) obj, tLObject, this.b, (byte) 29));
                return;
            case 4:
                tfa tfaVar = (tfa) obj;
                if (j != 0) {
                    tfaVar.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 5:
                wpa wpaVar = (wpa) obj;
                if (tL_error == null) {
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    wpaVar.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 6:
                an.h3(new nya((npb) obj, this.b, tLObject, (byte) 5));
                return;
            default:
                u2e u2eVar = (u2e) obj;
                u2eVar.getClass();
                an.h3(new nya(u2eVar, this.b, tLObject, (byte) 12));
                return;
        }
    }
}
