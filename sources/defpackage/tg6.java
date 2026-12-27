package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tg6 implements RequestDelegate {
    public final byte a;
    public final kh6 b;

    public tg6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new hc6(kh6Var, tLObject, (byte) 11));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    an.h3(kh6Var.B2);
                    return;
                }
                return;
            default:
                if (tL_error == null) {
                    jmc jmcVar = (jmc) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(jmcVar.chats.size(), jmcVar.dates.size());
                    int i = 0;
                    while (true) {
                        kh6 kh6Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = jmcVar.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(kh6Var2.a).getCurrentTime() - jmcVar.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = qo6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = qo6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = qo6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (yg2.n0(chat)) {
                                arrayList.add(qo6.a0("InactiveChatSignature", null, 2131748853, qo6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (yg2.T(chat)) {
                                arrayList.add(qo6.a0("InactiveChannelSignature", null, 2131748854, G));
                            } else {
                                arrayList.add(qo6.a0("InactiveChatSignature", null, 2131748853, qo6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            an.h3(new wg6(kh6Var2, arrayList, min, jmcVar, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
