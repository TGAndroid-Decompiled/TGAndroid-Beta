package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t76 implements RequestDelegate {
    public final byte a;
    public final k86 b;

    public t76(k86 k86Var, byte b) {
        this.a = b;
        this.b = k86Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new pk5(k86Var, tLObject, (byte) 28));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pl.e3(k86Var.y2);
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
                        k86 k86Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(k86Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = qf6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = qf6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = qf6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (oe2.n0(chat)) {
                                arrayList.add(qf6.a0("InactiveChatSignature", null, 2131748957, qf6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (oe2.T(chat)) {
                                arrayList.add(qf6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(qf6.a0("InactiveChatSignature", null, 2131748957, qf6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            pl.e3(new w76(k86Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
