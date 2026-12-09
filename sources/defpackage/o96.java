package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o96 implements RequestDelegate {
    public final byte a;
    public final fa6 b;

    public o96(fa6 fa6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String G;
        byte b = this.a;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new g76(fa6Var, tLObject, (byte) 3));
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(fa6Var.y2);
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
                        fa6 fa6Var2 = this.b;
                        if (i < min) {
                            TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                            int currentTime = (ConnectionsManager.getInstance(fa6Var2.a).getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                            if (currentTime < 30) {
                                G = kh6.G(currentTime, "Days", new Object[0]);
                            } else if (currentTime < 365) {
                                G = kh6.G(currentTime / 30, "Months", new Object[0]);
                            } else {
                                G = kh6.G(currentTime / 365, "Years", new Object[0]);
                            }
                            if (we2.n0(chat)) {
                                arrayList.add(kh6.a0("InactiveChatSignature", null, 2131748949, kh6.G(chat.participants_count, "Members", new Object[0]), G));
                            } else if (we2.T(chat)) {
                                arrayList.add(kh6.a0("InactiveChannelSignature", null, 2131748950, G));
                            } else {
                                arrayList.add(kh6.a0("InactiveChatSignature", null, 2131748949, kh6.G(chat.participants_count, "Members", new Object[0]), G));
                            }
                            i++;
                        } else {
                            bm.f3(new r96(fa6Var2, arrayList, min, tL_messages_inactiveChats, (byte) 0));
                            return;
                        }
                    }
                } else {
                    return;
                }
        }
    }
}
