package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c86 implements RequestDelegate {
    public final byte a;
    public final u86 b;

    public c86(u86 u86Var, byte b) {
        this.a = b;
        this.b = u86Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        u86 u86Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new e86(u86Var, tLObject, (byte) 0));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pl.e3(u86Var.y2);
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
                        u86 u86Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(u86Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = ag6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = ag6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = ag6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (ne2.n0(chat)) {
                                arrayList.add(ag6.a0("InactiveChatSignature", null, 2131748957, ag6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (ne2.T(chat)) {
                                arrayList.add(ag6.a0("InactiveChannelSignature", null, 2131748958, G));
                            } else {
                                arrayList.add(ag6.a0("InactiveChatSignature", null, 2131748957, ag6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            pl.e3(new g86(u86Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
