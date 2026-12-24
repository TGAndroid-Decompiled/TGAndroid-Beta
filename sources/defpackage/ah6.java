package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ah6 implements RequestDelegate {
    public final byte a;
    public final rh6 b;

    public ah6(rh6 rh6Var, byte b) {
        this.a = b;
        this.b = rh6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        rh6 rh6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new pc6(rh6Var, tLObject, (byte) 11));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cn.g3(rh6Var.B2);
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
                        rh6 rh6Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(rh6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = xo6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = xo6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = xo6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (hh2.n0(chat)) {
                                arrayList.add(xo6.a0("InactiveChatSignature", null, 2131748850, xo6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (hh2.T(chat)) {
                                arrayList.add(xo6.a0("InactiveChannelSignature", null, 2131748851, G));
                            } else {
                                arrayList.add(xo6.a0("InactiveChatSignature", null, 2131748850, xo6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            cn.g3(new dh6(rh6Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
