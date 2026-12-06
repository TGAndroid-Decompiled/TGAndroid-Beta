package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h86 implements RequestDelegate {
    public final byte a;
    public final z86 b;

    public h86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new j86(z86Var, tLObject, (byte) 0));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ul.e3(z86Var.y2);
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
                        z86 z86Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(z86Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = fg6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = fg6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = fg6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (se2.n0(chat)) {
                                arrayList.add(fg6.a0("InactiveChatSignature", null, 2131748958, fg6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (se2.T(chat)) {
                                arrayList.add(fg6.a0("InactiveChannelSignature", null, 2131748959, G));
                            } else {
                                arrayList.add(fg6.a0("InactiveChatSignature", null, 2131748958, fg6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            ul.e3(new l86(z86Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
