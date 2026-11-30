package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a66 implements RequestDelegate {
    public final byte a;
    public final s66 b;

    public a66(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new qi5(s66Var, tLObject, (byte) 29));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hl.d3(s66Var.C2);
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
                        s66 s66Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(s66Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = xd6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = xd6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = xd6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (gd2.n0(chat)) {
                                arrayList.add(xd6.a0("InactiveChatSignature", null, 2131748957, xd6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (gd2.T(chat)) {
                                arrayList.add(xd6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(xd6.a0("InactiveChatSignature", null, 2131748957, xd6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            hl.d3(new d66(s66Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
