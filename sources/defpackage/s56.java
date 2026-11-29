package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class s56 implements RequestDelegate {
    public final byte a;
    public final j66 b;

    public s56(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new hi5(j66Var, tLObject, (byte) 29));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hm.c3(j66Var.C2);
                    return;
                }
                return;
            default:
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    int min = Math.min(tL_messages_inactiveChats.chats.size(), tL_messages_inactiveChats.dates.size());
                    int i = 0;
                    while (true) {
                        j66 j66Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(j66Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = nd6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = nd6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = nd6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (de2.n0(chat)) {
                                arrayList.add(nd6.a0("InactiveChatSignature", null, 2131748933, nd6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (de2.T(chat)) {
                                arrayList.add(nd6.a0("InactiveChannelSignature", null, 2131748934, G));
                            } else {
                                arrayList.add(nd6.a0("InactiveChatSignature", null, 2131748933, nd6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            hm.c3(new v56(j66Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
