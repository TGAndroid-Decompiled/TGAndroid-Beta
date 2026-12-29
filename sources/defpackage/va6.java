package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class va6 implements RequestDelegate {
    public final byte a;
    public final kb6 b;

    public va6(kb6 kb6Var, byte b) {
        this.a = b;
        this.b = kb6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        kb6 kb6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new m66(kb6Var, tLObject, (byte) 11));
                return;
            case 1:
                if (mob.d(psb.boolTrue, tLObject)) {
                    nm.h3(kb6Var.B2);
                    return;
                }
                return;
            default:
                if (tL_error == null) {
                    dfd dfdVar = (dfd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(dfdVar.chats.size(), dfdVar.dates.size());
                    int i = 0;
                    while (true) {
                        kb6 kb6Var2 = this.b;
                        if (i < min) {
                            bxb bxbVar = dfdVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(kb6Var2.a).getCurrentTime() - dfdVar.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = fj6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = fj6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = fj6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (qe2.n0(bxbVar)) {
                                arrayList.add(fj6.a0("InactiveChatSignature", null, 2131748853, fj6.G(bxbVar.participants_count, "Members", new Object[0]), G));
                            } else if (qe2.T(bxbVar)) {
                                arrayList.add(fj6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(fj6.a0("InactiveChatSignature", null, 2131748853, fj6.G(bxbVar.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            nm.h3(new ya6(kb6Var2, arrayList, min, dfdVar, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
