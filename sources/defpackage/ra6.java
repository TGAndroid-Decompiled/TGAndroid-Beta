package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ra6 implements RequestDelegate {
    public final byte a;
    public final gb6 b;

    public ra6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new j66(gb6Var, tLObject, (byte) 11));
                return;
            case 1:
                if (emb.d(hqb.boolTrue, tLObject)) {
                    nm.h3(gb6Var.B2);
                    return;
                }
                return;
            default:
                if (tL_error == null) {
                    jcd jcdVar = (jcd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(jcdVar.chats.size(), jcdVar.dates.size());
                    int i = 0;
                    while (true) {
                        gb6 gb6Var2 = this.b;
                        if (i < min) {
                            tub tubVar = jcdVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(gb6Var2.a).getCurrentTime() - jcdVar.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = ki6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = ki6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = ki6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (pe2.n0(tubVar)) {
                                arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748853, ki6.G(tubVar.participants_count, "Members", new Object[0]), G));
                            } else if (pe2.T(tubVar)) {
                                arrayList.add(ki6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748853, ki6.G(tubVar.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            nm.h3(new ua6(gb6Var2, arrayList, min, jcdVar, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
